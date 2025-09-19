package raf.messages;

public class FeedRequest {

    private String[] companySymbols;

    public FeedRequest() {

    }

    public FeedRequest(String[] companySymbols) {
        this.companySymbols = companySymbols;
    }

    public String[] getCompanySymbols() {
        return companySymbols;
    }


}
