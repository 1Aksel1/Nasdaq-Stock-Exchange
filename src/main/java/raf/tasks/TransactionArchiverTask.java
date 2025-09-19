package raf.tasks;

import raf.entities.Transaction;

import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class TransactionArchiverTask implements Runnable{

    private BlockingQueue<Transaction> transactionBlockingQueue;
    private volatile boolean running;

    public TransactionArchiverTask(BlockingQueue<Transaction> transactionBlockingQueue) {
        this.transactionBlockingQueue = transactionBlockingQueue;
        this.running = true;

    }

    @Override
    public void run() {

        Transaction transaction = null;
        FileWriter fileWriter = null;

        try {

            fileWriter = new FileWriter("transactionsHistory.txt");


            while(running){

                transaction = transactionBlockingQueue.poll();

                if(transaction != null){

                        fileWriter.write(transaction.getDate() + " " + transaction.getSellUserUsername() + " sold "
                                + transaction.getNumberOfShares() + " shares of " + transaction.getSymbol() + " for the price of " + transaction.getPriceOfShares()
                                + "$ per share to " +  transaction.getBuyUserUsername() + "\n");

                        fileWriter.flush();

                }

            }

            fileWriter.close();
            System.out.println("TransactionArchiver stopped executing!");


        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }
}
