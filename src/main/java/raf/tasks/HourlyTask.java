package raf.tasks;

import raf.KryoNetServer;
import raf.NasdaqService;
import raf.ServerSide;
import raf.entities.Company;
import raf.messages.FeedResponse;

import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

public class HourlyTask extends TimerTask {

    private NasdaqService service;
    private KryoNetServer kryoNetServer;

    public HourlyTask(NasdaqService nasdaqService, KryoNetServer kryoNetServer) {
        this.service = nasdaqService;
        this.kryoNetServer = kryoNetServer;
    }

    @Override
    public void run() {

        ServerSide.currentDateTime = ServerSide.currentDateTime.plusHours(1).withMinute(0);
        boolean startOfTheDay = false;

        if(ServerSide.currentDateTime.getHour() == 0)
            startOfTheDay = true;

        Map<String, AtomicBoolean> stockPriceChangedMap = this.service.getStockPriceChangedInTheLastHourMap();
        List<Company> companyList = this.service.getCompanies();

        for(Company company : companyList) {

            double currentPrice = company.getCurrentPrice().get();

            if(startOfTheDay)
                company.getStartingPriceToday().set(currentPrice);

            company.getPriceByHourBuffer().add(currentPrice);

        }


        for(String symbol: stockPriceChangedMap.keySet()) {

            if(!stockPriceChangedMap.get(symbol).getAndSet(false)){

                Company company = null;

                for(Company c: companyList){

                    if(c.getSymbol().equals(symbol))
                        company = c;

                }

                double currentPrice = company.getCurrentPrice().get();

                double priceChange1h = (((company.getPriceByHourBuffer().getPriceAnHourAgo() - currentPrice) == 0) ? 0 : (-1.0 * (company.getPriceByHourBuffer().getPriceAnHourAgo() - currentPrice)));
                double priceChange24h = (((company.getPriceByHourBuffer().getPrice24HoursAgo() - currentPrice) == 0) ? 0 : (-1.0 * (company.getPriceByHourBuffer().getPrice24HoursAgo() - currentPrice)));
                double priceChange7d = (((company.getPriceByHourBuffer().getPrice7DaysAgo() - currentPrice) == 0) ? 0 : (-1.0 * (company.getPriceByHourBuffer().getPrice7DaysAgo() - currentPrice)));

                FeedResponse feedResponse = new FeedResponse(symbol,company.getCurrentPrice().get(),priceChange1h,priceChange24h,priceChange7d);

                kryoNetServer.sendFeedResponse(feedResponse);


            }

        }


    }


}
