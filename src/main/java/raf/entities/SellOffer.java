package raf.entities;

import java.util.concurrent.atomic.AtomicInteger;

public class SellOffer extends Offer {

    private final static AtomicInteger idCounter = new AtomicInteger(1);
    private final int id;
    private final String companySymbol;
    private final String username;
    private final int numberOfShares;
    private final double priceOfShares;

    public SellOffer(String companySymbol, String username, int numberOfShares, double priceOfShares) {
        super(true,"Offer placed successfully!","sell");
        this.id = idCounter.getAndAdd(1);
        this.companySymbol = companySymbol;
        this.username = username;
        this.numberOfShares = numberOfShares;
        this.priceOfShares = priceOfShares;
    }

    public int getId() {
        return id;
    }


    public String getCompanySymbol() {
        return companySymbol;
    }


    public String getUsername() {
        return username;
    }


    public int getNumberOfShares() {
        return numberOfShares;
    }

    public double getPriceOfShares() {
        return priceOfShares;
    }

    @Override
    public String toString() {
        return "SellOffer{" +
                "id=" + id +
                ", companySymbol='" + companySymbol + '\'' +
                ", username='" + username + '\'' +
                ", numberOfShares=" + numberOfShares +
                ", priceOfShares=" + priceOfShares +
                '}';
    }
}
