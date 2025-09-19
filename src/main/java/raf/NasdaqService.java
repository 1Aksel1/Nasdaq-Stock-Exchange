package raf;

import raf.entities.*;
import raf.messages.FeedResponse;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class NasdaqService {

    private final KryoNetServer kryoNetServer;
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<Transaction>> companyTransactionsMap = new ConcurrentHashMap<>();
    private final BlockingQueue<Transaction> transactionBlockingQueue = new ArrayBlockingQueue<>(10000);
    private final List<Company> companies;
    private final List<String> symbolsOfCompanies = new CopyOnWriteArrayList<>();
    private final ConcurrentHashMap<String, User> usersMap;
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<SellOffer>> askOfferMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<BuyOffer>> bidOfferMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicBoolean> stockPriceChangedInTheLastHourMap = new ConcurrentHashMap<>();

    public NasdaqService(KryoNetServer kryoNetServer) {

        this.kryoNetServer = kryoNetServer;
        this.companies = InitializeData.initializeCompanies();
        this.usersMap = InitializeData.initializeUsers();

        initializeSymbolsOfCompaniesList();
        initializeOfferMaps();
        initializeCompanyTransactionsMap();
        initializeStockPriceChangedMap();

        Thread transactionArchiverThread = new Thread(new raf.tasks.TransactionArchiverTask(transactionBlockingQueue));
        transactionArchiverThread.start();
    }

    public Offer createOffer(String username, String action, String symbol, int numberOfShares, double price) {

        User user = usersMap.get(username);
        Offer offer = null;

        if (user == null)
            return new Offer(false,"User with this username doesn't exist!");

        if (price <= 0 || numberOfShares <= 0)
            return new Offer(false,"The number of shares or the price of shares must be higher than 0!");

        if (!symbolsOfCompanies.contains(symbol))
            return new Offer(false,"Incorrect company symbol!");

        if (!action.equals("buy") && !action.equals("sell"))
            return new Offer(false,"Correct actions are: [buy] and [sell]! ");

        if (action.equals("buy")) {
            double transactionCost = numberOfShares * price;

            synchronized (user) {

                if (transactionCost <= (user.getBalance().get() + user.getBalancePending().get())) {

                    user.getBalancePending().addAndGet(-transactionCost);
                    offer = new BuyOffer(symbol, username, numberOfShares, price);

                    return offer;
                }

                return new Offer(false,"Insufficient balance for creating this order!");

            }

        } else {

            synchronized (user) {

                int numberOfUserShares = user.getNumberOfSharesPerCompany().get(symbol);
                int numberOfUserSharesPending = user.getNumberOfSharesPerCompanyPending().get(symbol);
                int totalAvailable = numberOfUserShares + numberOfUserSharesPending;

                if (numberOfShares <= totalAvailable) {

                    user.getNumberOfSharesPerCompanyPending().put(symbol, numberOfUserSharesPending - numberOfShares);
                    offer = new SellOffer(symbol, username, numberOfShares, price);

                    return offer;

                }

                return new Offer(false,"Insufficient number of stocks for creating this order!");

            }
        }

    }

    public void processOfferIfSuccessful(Offer offer) {

        if (!offer.isSuccessful()) {
            return;
        }

        if (offer.getType().equals("buy")) {
            processBuyOffer((BuyOffer) offer);
        } else if (offer.getType().equals("sell")) {
            processSellOffer((SellOffer) offer);
        }

    }

    private void processSellOffer(SellOffer sellOffer) {

        List<BuyOffer> buyOffers = bidOfferMap.get(sellOffer.getCompanySymbol());
        BuyOffer buyOfferMatch = null;
        double highestPrice = Double.MIN_VALUE;
        int numberOfShares = 0;

        for (BuyOffer buyOffer: buyOffers) {

            if (((buyOffer.getPriceOfShares() > highestPrice) ||
                    (buyOffer.getPriceOfShares() == highestPrice && buyOffer.getNumberOfShares() > numberOfShares)) &&
                    (!buyOffer.getUsername().equals(sellOffer.getUsername()))) {

                highestPrice = buyOffer.getPriceOfShares();
                numberOfShares = buyOffer.getNumberOfShares();
                buyOfferMatch = buyOffer;

            }

        }

        if (highestPrice >= sellOffer.getPriceOfShares()) {
            buyOffers.remove(buyOfferMatch);
            executeTransaction(buyOfferMatch, sellOffer, false);
        } else {
            askOfferMap.get(sellOffer.getCompanySymbol()).add(sellOffer);
        }
    }

    private void processBuyOffer(BuyOffer buyOffer) {

        List<SellOffer> sellOffers = askOfferMap.get(buyOffer.getCompanySymbol());
        SellOffer sellOfferMatch = null;
        double lowestPrice = Double.MAX_VALUE;
        int numberOfShares = 0;

        for (SellOffer sellOffer: sellOffers) {

            if (((sellOffer.getPriceOfShares() < lowestPrice) ||
                    (sellOffer.getPriceOfShares() == lowestPrice && sellOffer.getNumberOfShares() > numberOfShares)) &&
                    !sellOffer.getUsername().equals(buyOffer.getUsername())) {

                lowestPrice = sellOffer.getPriceOfShares();
                numberOfShares = sellOffer.getNumberOfShares();
                sellOfferMatch = sellOffer;

            }
        }

        if (lowestPrice <= buyOffer.getPriceOfShares()) {
            sellOffers.remove(sellOfferMatch);
            executeTransaction(buyOffer, sellOfferMatch, true);
        } else {
            bidOfferMap.get(buyOffer.getCompanySymbol()).add(buyOffer);
        }
    }

    private void executeTransaction(BuyOffer buyOffer, SellOffer sellOffer, boolean buyMatch) {

        User buyUser = usersMap.get(buyOffer.getUsername());
        User sellUser = usersMap.get(sellOffer.getUsername());

        Date dateOfTransaction = new Date();
        String companySymbol = sellOffer.getCompanySymbol();

        double priceForTransaction = buyMatch ? sellOffer.getPriceOfShares() : buyOffer.getPriceOfShares();
        int numberOfSharesForTransaction = Math.min(buyOffer.getNumberOfShares(), sellOffer.getNumberOfShares());

        if (buyUser.getId() < sellUser.getId()) {
            synchronized (buyUser) {
                synchronized (sellUser) {
                    updateClientsSharesAndBalances(sellUser, buyUser, companySymbol, numberOfSharesForTransaction, priceForTransaction, buyOffer);
                }
            }
        } else {
            synchronized (sellUser) {
                synchronized (buyUser) {
                    updateClientsSharesAndBalances(sellUser, buyUser, companySymbol, numberOfSharesForTransaction, priceForTransaction, buyOffer);
                }
            }
        }

        Transaction transaction = new Transaction(companySymbol, sellUser.getUsername(), buyUser.getUsername(),
                numberOfSharesForTransaction, priceForTransaction, new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(dateOfTransaction));

        companyTransactionsMap.get(companySymbol).add(transaction);

        try {
            transactionBlockingQueue.put(transaction);
        } catch (InterruptedException ignored) {

        }

        kryoNetServer.notifyTransactionParticipants(sellOffer.getUsername(), buyOffer.getUsername(), transaction);

        updateStockPrice(companySymbol, priceForTransaction);

        int buyRemaining = buyOffer.getNumberOfShares() - numberOfSharesForTransaction;
        int sellRemaining = sellOffer.getNumberOfShares() - numberOfSharesForTransaction;

        if (buyRemaining > 0) processBuyOffer(new BuyOffer(companySymbol, buyOffer.getUsername(), buyRemaining, buyOffer.getPriceOfShares()));
        if (sellRemaining > 0) processSellOffer(new SellOffer(companySymbol, sellOffer.getUsername(), sellRemaining, sellOffer.getPriceOfShares()));

    }

    private void updateClientsSharesAndBalances(User sellUser, User buyUser, String companySymbol,
                                                int numberOfSharesForTransaction, double priceOfSharesForTransaction, BuyOffer buyOffer) {
        Integer sellUserShares = sellUser.getNumberOfSharesPerCompany().get(companySymbol);
        Integer sellUserSharesPending = sellUser.getNumberOfSharesPerCompanyPending().get(companySymbol);

        sellUser.getNumberOfSharesPerCompany().put(companySymbol, sellUserShares - numberOfSharesForTransaction);
        sellUser.getNumberOfSharesPerCompanyPending().put(companySymbol, sellUserSharesPending + numberOfSharesForTransaction);
        sellUser.getBalance().addAndGet(priceOfSharesForTransaction * numberOfSharesForTransaction);

        double initialPrice = numberOfSharesForTransaction * buyOffer.getPriceOfShares();
        double actualPrice = numberOfSharesForTransaction * priceOfSharesForTransaction;

        buyUser.getBalancePending().addAndGet(initialPrice);
        buyUser.getBalance().addAndGet(-actualPrice);

        Integer buyUserShares = buyUser.getNumberOfSharesPerCompany().get(companySymbol);
        buyUser.getNumberOfSharesPerCompany().put(companySymbol, buyUserShares + numberOfSharesForTransaction);
    }

    private void updateStockPrice(String symbol, double price) {

        for (Company c : companies) {

            if (c.getSymbol().equals(symbol)) {
                c.getCurrentPrice().set(price);
            }

        }
        stockPriceChangedInTheLastHourMap.get(symbol).set(true);
        sendPriceChangeNotification(symbol, price);
    }

    private void sendPriceChangeNotification(String symbol, double currentPrice) {

        Company company = null;

        for (Company c : companies) {

            if (c.getSymbol().equals(symbol)) {
                company = c;
                break;
            }

        }

        if (company == null) {
            return;
        }

        double priceChange1h = currentPrice - company.getPriceByHourBuffer().getPriceAnHourAgo();
        double priceChange24h = currentPrice - company.getPriceByHourBuffer().getPrice24HoursAgo();
        double priceChange7d = currentPrice - company.getPriceByHourBuffer().getPrice7DaysAgo();

        FeedResponse feedResponse = new FeedResponse(symbol, currentPrice, priceChange1h, priceChange24h, priceChange7d);
        kryoNetServer.sendFeedResponse(feedResponse);

    }

    private void initializeSymbolsOfCompaniesList() {

        for (Company c : companies) {
            symbolsOfCompanies.add(c.getSymbol());
        }

    }

    private void initializeOfferMaps() {

        for (String symbol : symbolsOfCompanies) {

            askOfferMap.put(symbol, new CopyOnWriteArrayList<>());
            bidOfferMap.put(symbol, new CopyOnWriteArrayList<>());
        }

    }

    private void initializeCompanyTransactionsMap() {

        for (String symbol : symbolsOfCompanies) {
            companyTransactionsMap.put(symbol, new CopyOnWriteArrayList<>());
        }

    }

    private void initializeStockPriceChangedMap() {

        for (String symbol : symbolsOfCompanies) {
            stockPriceChangedInTheLastHourMap.put(symbol, new AtomicBoolean(false));
        }

    }

    public List<Company> getCompanies() { return companies; }

    public ConcurrentHashMap<String, AtomicBoolean> getStockPriceChangedInTheLastHourMap() { return stockPriceChangedInTheLastHourMap; }

    public ConcurrentHashMap<String, CopyOnWriteArrayList<Transaction>> getCompanyTransactionsMap() { return companyTransactionsMap; }

    public ConcurrentHashMap<String, CopyOnWriteArrayList<SellOffer>> getAskOfferMap() { return askOfferMap; }

    public ConcurrentHashMap<String, CopyOnWriteArrayList<BuyOffer>> getBidOfferMap() { return bidOfferMap; }

}
