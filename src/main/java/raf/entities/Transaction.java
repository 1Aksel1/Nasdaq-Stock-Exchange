package raf.entities;

import java.util.concurrent.atomic.AtomicInteger;

public class Transaction {

    private final static AtomicInteger idCounter = new AtomicInteger(1);
    private final int id;
    private final String symbol;
    private final String sellUserUsername;
    private final String buyUserUsername;
    private final int numberOfShares;
    private final double priceOfShares;
    private final String date;

    public Transaction(String symbol, String sellUserUsername, String buyUserUsername, int numberOfShares, double priceOfShares, String date) {
        this.id = idCounter.getAndAdd(1);
        this.symbol = symbol;
        this.sellUserUsername = sellUserUsername;
        this.buyUserUsername = buyUserUsername;
        this.numberOfShares = numberOfShares;
        this.priceOfShares = priceOfShares;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getSellUserUsername() {
        return sellUserUsername;
    }

    public String getBuyUserUsername() {
        return buyUserUsername;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public double getPriceOfShares() {
        return priceOfShares;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", symbol='" + symbol + '\'' +
                ", sellUserUsername='" + sellUserUsername + '\'' +
                ", buyUserUsername='" + buyUserUsername + '\'' +
                ", numberOfShares=" + numberOfShares +
                ", priceOfShares=" + priceOfShares +
                ", date='" + date + '\'' +
                '}';
    }

}
