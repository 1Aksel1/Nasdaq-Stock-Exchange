package raf.messages;

public class FeedResponse {

    private String symbol;
    private double currentPrice;
    private double priceChange1h;
    private double priceChange24h;
    private double priceChange7d;

    public FeedResponse() {
    }

    public FeedResponse(String symbol, double currentPrice, double priceChange1h, double priceChange24h, double priceChange7d) {
        this.symbol = symbol;
        this.currentPrice = currentPrice;
        this.priceChange1h = priceChange1h;
        this.priceChange24h = priceChange24h;
        this.priceChange7d = priceChange7d;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getPriceChange1h() {
        return priceChange1h;
    }

    public double getPriceChange24h() {
        return priceChange24h;
    }

    public double getPriceChange7d() {
        return priceChange7d;
    }
}

