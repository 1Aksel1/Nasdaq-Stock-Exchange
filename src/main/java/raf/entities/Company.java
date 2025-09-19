package raf.entities;

import com.google.common.util.concurrent.AtomicDouble;

import java.util.Date;

public class Company {

    private String symbol;
    private String name;
    private AtomicDouble startingPriceToday;
    private AtomicDouble currentPrice;
    private Date date;
    private PriceByHourBuffer priceByHourBuffer;

    public Company() {
    }

    public Company(String symbol, String name, Date date) {
        this.symbol = symbol;
        this.name = name;
        this.date = date;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AtomicDouble getStartingPriceToday() {
        return startingPriceToday;
    }

    public void setStartingPriceToday(AtomicDouble startingPriceToday) {
        this.startingPriceToday = startingPriceToday;
    }

    public AtomicDouble getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(AtomicDouble currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public PriceByHourBuffer getPriceByHourBuffer() {
        return priceByHourBuffer;
    }

    public void setPriceByHourBuffer(PriceByHourBuffer priceByHourBuffer) {
        this.priceByHourBuffer = priceByHourBuffer;
    }
}
