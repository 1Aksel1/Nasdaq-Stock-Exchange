package raf.entities;

import com.google.common.util.concurrent.AtomicDouble;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class User {

    private final static AtomicInteger idCounter = new AtomicInteger(1);

    private final int id;
    private String username;
    private AtomicDouble balance;
    private AtomicDouble balancePending;
    private ConcurrentHashMap<String,Integer> numberOfSharesPerCompany = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String,Integer> numberOfSharesPerCompanyPending = new ConcurrentHashMap<>();

    public User(String username, AtomicDouble balance, List<String> companySymbols) {
        this.id = idCounter.getAndAdd(1);
        this.username = username;
        this.balance = balance;
        this.setBalancePending(new AtomicDouble(0));
        this.initializeNumberOfSharesPerCompany(companySymbols);
    }

    private void initializeNumberOfSharesPerCompany(List<String> companySymbols){

        for(String symbol: companySymbols){
            numberOfSharesPerCompany.put(symbol,0);
            numberOfSharesPerCompanyPending.put(symbol,0);
        }

    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public AtomicDouble getBalance() {
        return balance;
    }

    public void setBalance(AtomicDouble balance) {
        this.balance = balance;
    }

    public ConcurrentHashMap<String, Integer> getNumberOfSharesPerCompany() {
        return numberOfSharesPerCompany;
    }

    public void setNumberOfSharesPerCompany(ConcurrentHashMap<String, Integer> numberOfSharesPerCompany) {
        this.numberOfSharesPerCompany = numberOfSharesPerCompany;
    }

    public AtomicDouble getBalancePending() {
        return balancePending;
    }

    public void setBalancePending(AtomicDouble balancePending) {
        this.balancePending = balancePending;
    }

    public ConcurrentHashMap<String, Integer> getNumberOfSharesPerCompanyPending() {
        return numberOfSharesPerCompanyPending;
    }

    public void setNumberOfSharesPerCompanyPending(ConcurrentHashMap<String, Integer> numberOfSharesPerCompanyPending) {
        this.numberOfSharesPerCompanyPending = numberOfSharesPerCompanyPending;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", balance=" + balance +
                ", numberOfSharesPerCompany=" + numberOfSharesPerCompany +
                ", balancePending=" + balancePending +
                ", numberOfSharesPerCompanyPending=" + numberOfSharesPerCompanyPending +
                '}';
    }

}
