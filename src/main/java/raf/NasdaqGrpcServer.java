package raf;

import io.grpc.stub.StreamObserver;
import raf.entities.*;
import raf.gRPC.*;

import java.text.SimpleDateFormat;
import java.util.*;

public class NasdaqGrpcServer extends NasdaqServiceGrpc.NasdaqServiceImplBase {

    private final NasdaqService service;

    public NasdaqGrpcServer(NasdaqService service) {
        this.service = service;
    }

    @Override
    public void getAllCompanies(Empty request, StreamObserver<GeneralCompanyInfo> responseObserver) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        for (Company company : service.getCompanies()) {

            GeneralCompanyInfo generalCompanyInfo = GeneralCompanyInfo.newBuilder()
                    .setSymbol(company.getSymbol())
                    .setName(company.getName())
                    .setStartingPriceToday(Double.toString(company.getStartingPriceToday().get()))
                    .setPriceChange((-1.0) * (company.getStartingPriceToday().get() - company.getCurrentPrice().get()))
                    .setDate(sdf.format(company.getDate()))
                    .build();

            responseObserver.onNext(generalCompanyInfo);

        }

        responseObserver.onCompleted();

    }

    @Override
    public void ask(AskOrBidRequest request, StreamObserver<AskOrBidOfferResponse> responseObserver) {

        String symbol = request.getSymbol();

        if (service.getAskOfferMap().get(symbol) == null) {
            responseObserver.onCompleted();
            return;
        }

        int numberOfOffersRequested = request.getNumberOfOffers();
        int numberOfElementsAdded = 0;

        List<SellOffer> listOfSellOffers = new ArrayList<>(service.getAskOfferMap().get(symbol));

        Collections.sort(listOfSellOffers, (o1, o2) -> {
            double difference = o1.getPriceOfShares() - o2.getPriceOfShares();
            if (difference == 0.0)
                return -1 * (o1.getNumberOfShares() - o2.getNumberOfShares());
            return (difference > 0.0) ? 1 : -1;
        });

        for (SellOffer sellOffer : listOfSellOffers) {

            if (numberOfElementsAdded == numberOfOffersRequested)
                break;

            AskOrBidOfferResponse responseEntity = AskOrBidOfferResponse.newBuilder()
                    .setSymbol(sellOffer.getCompanySymbol())
                    .setNumberOfShares(sellOffer.getNumberOfShares())
                    .setPriceOfShares(sellOffer.getPriceOfShares())
                    .build();

            numberOfElementsAdded++;

            responseObserver.onNext(responseEntity);
        }

        responseObserver.onCompleted();

    }

    @Override
    public void bid(AskOrBidRequest request, StreamObserver<AskOrBidOfferResponse> responseObserver) {

        String symbol = request.getSymbol();

        if (service.getBidOfferMap().get(symbol) == null) {
            responseObserver.onCompleted();
            return;
        }

        int numberOfOffersRequested = request.getNumberOfOffers();
        int numberOfElementsAdded = 0;

        List<BuyOffer> listOfBuyOffers = new ArrayList<>(service.getBidOfferMap().get(symbol));

        Collections.sort(listOfBuyOffers, (o1, o2) -> {
            double difference = o1.getPriceOfShares() - o2.getPriceOfShares();
            if (difference == 0.0)
                return o1.getNumberOfShares() - o2.getNumberOfShares();
            return (difference > 0.0) ? -1 : 1;
        });

        for (BuyOffer buyOffer : listOfBuyOffers) {

            if (numberOfElementsAdded == numberOfOffersRequested)
                break;

            AskOrBidOfferResponse responseEntity = AskOrBidOfferResponse.newBuilder()
                    .setSymbol(buyOffer.getCompanySymbol())
                    .setNumberOfShares(buyOffer.getNumberOfShares())
                    .setPriceOfShares(buyOffer.getPriceOfShares())
                    .build();

            numberOfElementsAdded++;

            responseObserver.onNext(responseEntity);
        }

        responseObserver.onCompleted();

    }

    @Override
    public void getCompanyTransactionsForDate(CompanyTransactionsRequest request, StreamObserver<TransactionResponse> responseObserver) {

        String symbol = request.getSymbol();

        if (service.getCompanyTransactionsMap().get(symbol) == null) {
            responseObserver.onCompleted();
            return;
        }

        String day = request.getDay();

        List<Transaction> transactionList = new ArrayList<>(service.getCompanyTransactionsMap().get(symbol));

        for (Transaction transaction : transactionList) {
            if (transaction.getDate().startsWith(day)) {
                TransactionResponse transactionResponse = TransactionResponse.newBuilder()
                        .setSymbol(transaction.getSymbol())
                        .setSellUserUsername(transaction.getSellUserUsername())
                        .setBuyUserUsername(transaction.getBuyUserUsername())
                        .setNumberOfShares(transaction.getNumberOfShares())
                        .setPriceOfShares(transaction.getPriceOfShares())
                        .setDate(transaction.getDate())
                        .build();

                responseObserver.onNext(transactionResponse);
            }
        }

        responseObserver.onCompleted();

    }

    @Override
    public void order(OrderRequest request, StreamObserver<OrderResponse> responseObserver) {

        Offer offer = service.createOffer(
                request.getUsername(),
                request.getAction(),
                request.getSymbol(),
                request.getNumberOfShares(),
                request.getPrice()
        );

        OrderResponse response = OrderResponse.newBuilder()
                .setMessage(offer.getMessage())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();

        service.processOfferIfSuccessful(offer);

    }

}