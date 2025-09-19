package raf;

import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.google.common.util.concurrent.AtomicDouble;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import raf.gRPC.*;
import raf.messages.*;

import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class ClientSide implements Runnable{

    private NasdaqServiceGrpc.NasdaqServiceBlockingStub blockingStub;
    private NasdaqServiceGrpc.NasdaqServiceStub asyncStub;

    private String username;
    private static AtomicBoolean loggedIn = new AtomicBoolean(false);
    private boolean autoGenerate;

    public static int DEFAULT_CLIENT_READ_BUFFER_SIZE = 1000000;
    public static int DEFAULT_CLIENT_WRITE_BUFFER_SIZE = 1000000;

    private List<String> companySymbols = new CopyOnWriteArrayList<String>();
    private Map<String, AtomicDouble> companySharePriceMap = new ConcurrentHashMap<String, AtomicDouble>();
    private Map<String,Integer> symbolRowFeedMap = new ConcurrentHashMap<String, Integer>();

    private volatile Thread thread = null;
    volatile boolean running = false;

    private Client client;
    private String hostname;
    private int portNumber;

    public void start() throws IOException {

        client.start();
        connect();
        if (thread == null) {
            thread = new Thread(this);
            thread.start();
        }

    }
    public void stop() {

        Thread stopThread = thread;
        thread = null;
        running = false;
        if (stopThread != null)
            stopThread.interrupt();

    }

    public void run() {

        if(autoGenerate) {

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        try (BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))) {

            String userInput;
            running = true;

            while (running) {

                userInput = stdIn.readLine();
                if (userInput == null) break;

                String lower = userInput.toLowerCase(Locale.ROOT).trim();
                String[] parts = userInput.trim().split("\\s+");

                if (lower.equals("bye")) {
                    running = false;
                } else if (lower.equals("help")) {
                    handleHelp();
                } else if (lower.startsWith("feed")) {
                    handleFeed(parts);
                } else if (lower.startsWith("ask") || lower.startsWith("bid")) {
                    handleAskOrBid(parts, lower);
                } else if (lower.startsWith("transactions")) {
                    handleTransactions(parts);
                } else if (lower.startsWith("order") && ClientSide.loggedIn.get()) {
                    handleOrder(parts);
                } else {
                    System.out.println("Unknown command. Type 'help' for options.");
                }

                if (!client.isConnected() && running) {
                    connect();
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            running = false;
            System.out.println("Disconnected");
            client.close();
        }
    }

    private void registerListener(ClientSide clientSide) {
        client.addListener(new Listener() {
            public void connected (Connection connection) {
                if(username.length() >= 1){
                    Login loginMessage = new Login(username);
                    client.sendTCP(loginMessage);
                }
            }

            public void received (Connection connection, Object object) {

                if (object instanceof InfoMessage) {
                    InfoMessage message = (InfoMessage)object;
                    System.out.println(message.getTxt());
                    return;
                }

                if(object instanceof FeedResponse){

                    FeedResponse feed = (FeedResponse) object;

                    System.out.print(feed.getSymbol() + " " + feed.getCurrentPrice() + " | ");
                    System.out.print("1h: " + formatChange(feed.getPriceChange1h()) + " ");
                    System.out.print("24h: " + formatChange(feed.getPriceChange24h()) + " ");
                    System.out.println("7d: " + formatChange(feed.getPriceChange7d()));

                    return;
                }

                if(object instanceof LoginResponse) {


                    LoginResponse loginResponse = (LoginResponse) object;
                    ClientSide.loggedIn.set(loginResponse.isLoggedIn());

                    if(loginResponse.isLoggedIn()){
                        System.out.println(username + " logged in!");

                        if(clientSide.autoGenerate)
                            clientSide.generateOffers();

                    }else{
                        System.out.println(username + " doesn't exist!");
                    }

                }

            }

        });
    }

    private String formatChange(double change) {
        return (change > 0 ? "+" : "") + change + "$";
    }

    private void handleHelp() {
        System.out.println("Available commands:");
        System.out.println("  feed <symbols...>       - Subscribe to feed for symbols (e.g. feed APPL MSFT V TSLA)");
        System.out.println("  ask <symbol> <count>    - View ask offers");
        System.out.println("  bid <symbol> <count>    - View bid offers");
        System.out.println("  transactions <symbol> <dd-mm-yyyy> - View transactions for a day");
        System.out.println("  order <symbol> <buy|sell> <price> <shares> - Place an order");
        System.out.println("  bye                     - Disconnect");
    }

    private void handleFeed(String[] parts) {
        if (parts.length < 2) {
            System.out.println("Usage: feed <symbols...>");
            return;
        }

        List<String> newValidSymbols = new ArrayList<>();
        Set<String> addedSymbols = new HashSet<>();

        for (int i = 1; i < parts.length; i++) {
            String symbol = parts[i].trim().toUpperCase();

            if (!companySymbols.contains(symbol)) {
                System.out.println("Warning: Company '" + symbol + "' does not exist. Ignored.");
                continue;
            }

            if (addedSymbols.contains(symbol)) {
                System.out.println("Warning: Duplicate symbol '" + symbol + "' ignored.");
                continue;
            }

            if (this.getSymbolRowFeedMap().containsKey(symbol)) {
                System.out.println("Already subscribed to '" + symbol + "', skipping.");
                continue;
            }

            newValidSymbols.add(symbol);
            addedSymbols.add(symbol);
        }

        if (newValidSymbols.isEmpty()) {
            System.out.println("No new valid symbols provided. Nothing added.");
            return;
        }

        FeedRequest feedRequest = new FeedRequest(newValidSymbols.toArray(new String[0]));
        client.sendTCP(feedRequest);

        System.out.println("Subscribed to: " + String.join(", ", newValidSymbols));
    }

    private void handleAskOrBid(String[] parts, String lower) {
        if (parts.length < 3) {
            System.out.println("Usage: " + parts[0] + " <symbol> <count>");
            return;
        }

        String symbol = parts[1];
        int numberOfOffers;
        try {
            numberOfOffers = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + parts[2]);
            return;
        }

        AskOrBidRequest request = AskOrBidRequest.newBuilder()
                .setSymbol(symbol)
                .setNumberOfOffers(numberOfOffers)
                .build();

        Iterator<AskOrBidOfferResponse> offers = lower.startsWith("ask") ?
                blockingStub.ask(request) : blockingStub.bid(request);

        while (offers.hasNext()) {
            AskOrBidOfferResponse response = offers.next();
            System.out.println(response.getSymbol() + " " + response.getNumberOfShares() +
                    " " + response.getPriceOfShares() + "$");
        }
    }

    private void handleTransactions(String[] parts) {
        if (parts.length < 3) {
            System.out.println("Usage: transactions <symbol> <dd-mm-yyyy>");
            return;
        }

        String symbol = parts[1];
        String day = parts[2];

        CompanyTransactionsRequest transactionsRequest = CompanyTransactionsRequest.newBuilder()
                .setSymbol(symbol)
                .setDay(day)
                .build();

        Iterator<TransactionResponse> companyTransactions =
                blockingStub.getCompanyTransactionsForDate(transactionsRequest);

        while (companyTransactions.hasNext()) {
            TransactionResponse response = companyTransactions.next();
            System.out.println(response.getDate() + " " + response.getSymbol() + " " +
                    response.getSellUserUsername() + " " + response.getBuyUserUsername() +
                    " " + response.getNumberOfShares() + " " + response.getPriceOfShares() + "$");
        }
    }

    private void handleOrder(String[] parts) {
        if (parts.length < 5) {
            System.out.println("Usage: order <symbol> <buy|sell> <price> <shares>");
            return;
        }

        String symbol = parts[1];
        String action = parts[2];
        double price;
        int numberOfShares;

        try {
            price = Double.parseDouble(parts[3]);
            numberOfShares = Integer.parseInt(parts[4]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number in order command.");
            return;
        }

        OrderRequest orderRequest = OrderRequest.newBuilder()
                .setSymbol(symbol)
                .setAction(action)
                .setUsername(this.username)
                .setPrice(price)
                .setNumberOfShares(numberOfShares)
                .build();

        OrderResponse orderResponse = blockingStub.order(orderRequest);
        System.out.println(orderResponse.getMessage());
    }

    private void generateOffers() {

        Random random = new Random();

        int offersPerAction = 7;

        generateOffersForAction("sell", offersPerAction, random);
        generateOffersForAction("buy", offersPerAction, random);

    }

    private void generateOffersForAction(String action, int maxOffers, Random random) {

        int counter = 0;

        while (counter < maxOffers) {
            String symbol = companySymbols.get(random.nextInt(companySymbols.size()));

            if (symbol.equals("V") && !(username.equals("user1") || username.equals("user2"))) {
                continue;
            }

            double currentStockPrice = companySharePriceMap.get(symbol).get();
            double calculatedPrice = currentStockPrice + getDeltaForPrice(-7.5, 7.5, currentStockPrice);
            int numberOfShares = 50 + getDeltaForNumberOfShares(-25.0, 25.0, 50);

            OrderRequest orderRequest = OrderRequest.newBuilder()
                    .setSymbol(symbol)
                    .setAction(action)
                    .setUsername(username)
                    .setPrice(calculatedPrice)
                    .setNumberOfShares(numberOfShares)
                    .build();

            OrderResponse orderResponse = blockingStub.order(orderRequest);
            if (!orderResponse.getMessage().equals("Offer placed successfully!")) {
                continue;
            }

            System.out.println(orderResponse.getMessage());

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            counter++;
        }

    }

    private double getDeltaForPrice(double minPercentBound,double maxPercentBound,double price){

        Random random = new Random();

        double percentChange = minPercentBound + (maxPercentBound - minPercentBound) * random.nextDouble();
        double delta = price * percentChange/100.0;

        return delta;

    }

    private int getDeltaForNumberOfShares(double minPercentBound,double maxPercentBound,int numberOfShares){

        Random random = new Random();

        double percentChange = minPercentBound + (maxPercentBound - minPercentBound) * random.nextDouble();
        double delta = numberOfShares * percentChange/100.0;

        return (int) delta;

    }

    public void connect() throws IOException {
        client.connect(1000, "nasdaq-server", this.portNumber);
    }

    public ClientSide(String username,boolean autoGenerate) {

        this.client = new Client(DEFAULT_CLIENT_WRITE_BUFFER_SIZE,DEFAULT_CLIENT_READ_BUFFER_SIZE);
        this.portNumber = 7777;
        this.hostname = "nasdaq-server";
        this.username = username;
        this.autoGenerate = autoGenerate;

        KryoUtil.registerKryoClasses(client.getKryo());
        registerListener(this);

        ManagedChannel channel = ManagedChannelBuilder.forAddress("nasdaq-server",1337)
                .usePlaintext()
                .build();

        this.blockingStub = NasdaqServiceGrpc.newBlockingStub(channel);
        this.asyncStub = NasdaqServiceGrpc.newStub(channel);

        Iterator<GeneralCompanyInfo> companiesGeneralIterator = blockingStub.getAllCompanies(Empty.newBuilder().build());

        printGeneralCompanyInfoAndInitializeData(companiesGeneralIterator,this);

    }

    public static void main(String[] args) {

        String username = "";
        boolean autoGenerate = false;

        if(args.length >= 1) {
            username = args[0];
        }

        if(args.length == 2 && "auto".equals(args[1])){
            autoGenerate = true;
        }

        System.out.println("Username: " + username + ", autoGenerate: " + autoGenerate);

        ClientSide clientSide = new ClientSide(username,autoGenerate);

        try{

            clientSide.start();

        }catch(IOException e) {
            e.printStackTrace();
            System.err.println("Error:"+e.getMessage());
            System.exit(-1);
        }

    }

    public static void printGeneralCompanyInfoAndInitializeData(Iterator<GeneralCompanyInfo> companies, ClientSide clientSide) {

        Map<String, AtomicDouble> priceMap = new ConcurrentHashMap<>();
        List<String> symbols = new CopyOnWriteArrayList<>();

        System.out.println("Welcome to NASDAQ!\n");
        System.out.println("Stock Screener - FORMAT: Symbol | Name | Date | Starting price | Change\n");

        while (companies.hasNext()) {
            GeneralCompanyInfo info = companies.next();
            priceMap.put(info.getSymbol(), new AtomicDouble(Double.parseDouble(info.getStartingPriceToday())));
            symbols.add(info.getSymbol());
            printGeneralInfo(info);
        }

        clientSide.companySymbols = symbols;
        clientSide.companySharePriceMap = priceMap;

    }

    public static void printGeneralInfo(GeneralCompanyInfo info) {

        System.out.printf("%s | %s | %s | $%s | %s$%n",
                info.getSymbol(),
                info.getName(),
                info.getDate(),
                info.getStartingPriceToday(),
                (info.getPriceChange() >= 0 ? "+" : "") + info.getPriceChange());

    }

    public Map<String, Integer> getSymbolRowFeedMap() {
        return symbolRowFeedMap;
    }

}
