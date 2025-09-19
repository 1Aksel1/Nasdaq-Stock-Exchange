package raf;

import com.google.common.util.concurrent.AtomicDouble;
import raf.entities.Company;
import raf.entities.PriceByHourBuffer;
import raf.entities.User;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class InitializeData {

    private static final List<String> USERNAMES = new ArrayList<>();
    private static final Map<String, String> COMPANY_INFO = new HashMap<>();

    static {

        USERNAMES.addAll(Arrays.asList(
                "user1","user2","user3","user4","user5","user6",
                "user7","user8","user9","user10","user11"
        ));

        COMPANY_INFO.put("APPL", "Apple Inc. Common Stock");
        COMPANY_INFO.put("MSFT", "Microsoft Corporation Common Stock");
        COMPANY_INFO.put("GOOG", "Alphabet Inc. Class C Capital Stock");
        COMPANY_INFO.put("AMZN", "Amazon.com, Inc. Common Stock");
        COMPANY_INFO.put("TSLA", "Tesla, Inc. Common Stock");
        COMPANY_INFO.put("META", "Meta Platforms, Inc. Class A Common Stock");
        COMPANY_INFO.put("NVDA", "NVIDIA Corporation Common Stock");
        COMPANY_INFO.put("ADBE", "Adobe Inc. Common Stock");
        COMPANY_INFO.put("MA", "Mastercard Incorporated Common Stock");
        COMPANY_INFO.put("NFLX", "Netflix, Inc. Common Stock");
        COMPANY_INFO.put("V", "Visa Inc.");
        COMPANY_INFO.put("WMT", "Walmart Inc. Common Stock");
    }

    public static List<String> getUsernameList() {
        return new ArrayList<>(USERNAMES);
    }

    public static List<String> getCompanySymbolsList() {
        return new ArrayList<>(COMPANY_INFO.keySet());
    }

    public static ConcurrentHashMap<String, User> initializeUsers() {

        List<String> companySymbols = getCompanySymbolsList();

        ConcurrentHashMap<String, User> userMap = new ConcurrentHashMap<>();

        for (String username : USERNAMES) {
            User user = new User(username, new AtomicDouble(250000), companySymbols);
            setSharesForUser(user, companySymbols);
            userMap.put(username, user);
        }

        return userMap;

    }

    private static void setSharesForUser(User user, List<String> symbols){

        for(String symbol: symbols){

            if(symbol.equals("V") && !(user.getUsername().equals("user1") || user.getUsername().equals("user2")))
                continue;

            user.getNumberOfSharesPerCompany().put(symbol,250);

        }

    }

    public static List<Company> initializeCompanies() {

        List<Company> companies = new CopyOnWriteArrayList<>();
        List<Double> initialPrices = Arrays.asList(
                161.10, 283.49, 105.22, 97.83, 180.54, 214.00,
                264.95, 369.89, 361.78, 331.03, 227.81, 149.34
        );

        int i = 0;

        for (Map.Entry<String, String> entry : COMPANY_INFO.entrySet()) {

            String symbol = entry.getKey();
            String name = entry.getValue();
            double price = initialPrices.get(i++);

            Company company = new Company(symbol, name, new Date());

            PriceByHourBuffer buffer = initializeCircledBuffer(price);
            company.setCurrentPrice(new AtomicDouble(buffer.getPriceAnHourAgo()));
            company.setStartingPriceToday(new AtomicDouble(
                    buffer.getPriceSpecifiedHoursDaysAgo(ServerSide.currentDateTime.getHour())
            ));
            company.setPriceByHourBuffer(buffer);

            companies.add(company);

        }

        return companies;

    }


    private static PriceByHourBuffer initializeCircledBuffer(double price){

        PriceByHourBuffer priceByHourBuffer = new PriceByHourBuffer();

        for(int i=0;i<168;i++){
            priceByHourBuffer.add(price + getDeltaForPrice(-7.5,7.5,price));
        }

        priceByHourBuffer.add(price);

        return priceByHourBuffer;

    }

    private static double getDeltaForPrice(double minPercentBound,double maxPercentBound,double price){

        Random random = new Random();

        double percentChange = minPercentBound + (maxPercentBound - minPercentBound) * random.nextDouble();
        double delta = price * percentChange/100.0;

        return delta;

    }

}
