package raf;

import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;
import raf.entities.Transaction;
import raf.messages.*;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class KryoNetServer implements Runnable {

    private volatile Thread thread = null;

    private List<String> usernameList = InitializeData.getUsernameList();

    ConcurrentMap<String, Connection> userConnectionMap = new ConcurrentHashMap<String, Connection>();
    ConcurrentMap<Connection, String> connectionUserMap = new ConcurrentHashMap<Connection, String>();
    ConcurrentMap<String, CopyOnWriteArrayList<Connection>> companyFeedSubscriptionMap = new ConcurrentHashMap<String, CopyOnWriteArrayList<Connection>>();

    volatile boolean running = false;
    final Server server;
    final int portNumber;

    public KryoNetServer(int portNumber) {
        this.server = new Server();
        this.portNumber = portNumber;
        this.initializeSubscriptionFeedMap();
        KryoUtil.registerKryoClasses(server.getKryo());
        registerListener();

    }

    private void registerListener() {
        server.addListener(new Listener() {

            public void received (Connection connection, Object object) {

                if (object instanceof Login) {

                    Login login = (Login)object;
                    String username = login.getUsername();

                    if(usernameList.contains(username)){
                        newUserLogged(username,connection);
                        connection.sendTCP(new LoginResponse(username,true));
                    }else{
                        connection.sendTCP(new LoginResponse(username,false));
                    }

                    return;
                }

                if (object instanceof FeedRequest) {
                    FeedRequest feedRequest = (FeedRequest) object;

                    for(String symbol: feedRequest.getCompanySymbols())
                        companyFeedSubscriptionMap.get(symbol).add(connection);

                    return;
                }

            }

            public void disconnected(Connection connection) {
                String user = connectionUserMap.get(connection);

                if(user!=null) {
                    connectionUserMap.remove(connection);
                    userConnectionMap.remove(user);

                    for(String symbol : companyFeedSubscriptionMap.keySet()){

                        if(companyFeedSubscriptionMap.get(symbol).contains(connection))
                            companyFeedSubscriptionMap.get(symbol).remove(connection);

                    }

                }
            }

        });
    }

    private void newUserLogged(String username, Connection connection) {
        userConnectionMap.put(username, connection);
        connectionUserMap.put(connection, username);
    }

    public void notifyTransactionParticipants(String sellUserUsername, String buyUserUsername, Transaction transaction) {

        Connection connection1 = userConnectionMap.get(sellUserUsername);
        Connection connection2 = userConnectionMap.get(buyUserUsername);


        if(connection1 != null && connection1.isConnected()){
            connection1.sendTCP(new InfoMessage(transaction.getDate() + " you sold " + transaction.getNumberOfShares() + " shares of " + transaction.getSymbol() + " for the price of " + transaction.getPriceOfShares()
                    + "$ per share to " +  transaction.getBuyUserUsername() + "!"));
        }

        if(connection2 != null && connection2.isConnected()){
            connection2.sendTCP(new InfoMessage(transaction.getDate() + " " + transaction.getSellUserUsername() + " sold " + transaction.getNumberOfShares() + " shares of " + transaction.getSymbol() + " for the price of " + transaction.getPriceOfShares()
                    + "$ per share to you!" ));
        }


    }

    public void sendFeedResponse(FeedResponse feedResponse){

        String symbol = feedResponse.getSymbol();

        for(Connection connection: companyFeedSubscriptionMap.get(symbol)){

            if(connection.isConnected())
                connection.sendTCP(feedResponse);

        }

    }

    public void start() throws IOException {
        server.start();
        server.bind(portNumber);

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
    @Override
    public void run() {
        running = true;

        while(running) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    public void initializeSubscriptionFeedMap(){

        List<String> companySymbols = InitializeData.getCompanySymbolsList();

        for(String symbol: companySymbols)
            companyFeedSubscriptionMap.put(symbol,new CopyOnWriteArrayList<Connection>());

    }


}
