package raf.gRPC;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.24.0)",
    comments = "Source: nasdaq.proto")
public final class NasdaqServiceGrpc {

  private NasdaqServiceGrpc() {}

  public static final String SERVICE_NAME = "NasdaqService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<raf.gRPC.Empty,
      raf.gRPC.GeneralCompanyInfo> getGetAllCompaniesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAllCompanies",
      requestType = raf.gRPC.Empty.class,
      responseType = raf.gRPC.GeneralCompanyInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<raf.gRPC.Empty,
      raf.gRPC.GeneralCompanyInfo> getGetAllCompaniesMethod() {
    io.grpc.MethodDescriptor<raf.gRPC.Empty, raf.gRPC.GeneralCompanyInfo> getGetAllCompaniesMethod;
    if ((getGetAllCompaniesMethod = NasdaqServiceGrpc.getGetAllCompaniesMethod) == null) {
      synchronized (NasdaqServiceGrpc.class) {
        if ((getGetAllCompaniesMethod = NasdaqServiceGrpc.getGetAllCompaniesMethod) == null) {
          NasdaqServiceGrpc.getGetAllCompaniesMethod = getGetAllCompaniesMethod =
              io.grpc.MethodDescriptor.<raf.gRPC.Empty, raf.gRPC.GeneralCompanyInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getAllCompanies"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.GeneralCompanyInfo.getDefaultInstance()))
              .setSchemaDescriptor(new NasdaqServiceMethodDescriptorSupplier("getAllCompanies"))
              .build();
        }
      }
    }
    return getGetAllCompaniesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest,
      raf.gRPC.AskOrBidOfferResponse> getAskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ask",
      requestType = raf.gRPC.AskOrBidRequest.class,
      responseType = raf.gRPC.AskOrBidOfferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest,
      raf.gRPC.AskOrBidOfferResponse> getAskMethod() {
    io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest, raf.gRPC.AskOrBidOfferResponse> getAskMethod;
    if ((getAskMethod = NasdaqServiceGrpc.getAskMethod) == null) {
      synchronized (NasdaqServiceGrpc.class) {
        if ((getAskMethod = NasdaqServiceGrpc.getAskMethod) == null) {
          NasdaqServiceGrpc.getAskMethod = getAskMethod =
              io.grpc.MethodDescriptor.<raf.gRPC.AskOrBidRequest, raf.gRPC.AskOrBidOfferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ask"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.AskOrBidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.AskOrBidOfferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NasdaqServiceMethodDescriptorSupplier("ask"))
              .build();
        }
      }
    }
    return getAskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest,
      raf.gRPC.AskOrBidOfferResponse> getBidMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "bid",
      requestType = raf.gRPC.AskOrBidRequest.class,
      responseType = raf.gRPC.AskOrBidOfferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest,
      raf.gRPC.AskOrBidOfferResponse> getBidMethod() {
    io.grpc.MethodDescriptor<raf.gRPC.AskOrBidRequest, raf.gRPC.AskOrBidOfferResponse> getBidMethod;
    if ((getBidMethod = NasdaqServiceGrpc.getBidMethod) == null) {
      synchronized (NasdaqServiceGrpc.class) {
        if ((getBidMethod = NasdaqServiceGrpc.getBidMethod) == null) {
          NasdaqServiceGrpc.getBidMethod = getBidMethod =
              io.grpc.MethodDescriptor.<raf.gRPC.AskOrBidRequest, raf.gRPC.AskOrBidOfferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "bid"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.AskOrBidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.AskOrBidOfferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NasdaqServiceMethodDescriptorSupplier("bid"))
              .build();
        }
      }
    }
    return getBidMethod;
  }

  private static volatile io.grpc.MethodDescriptor<raf.gRPC.CompanyTransactionsRequest,
      raf.gRPC.TransactionResponse> getGetCompanyTransactionsForDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getCompanyTransactionsForDate",
      requestType = raf.gRPC.CompanyTransactionsRequest.class,
      responseType = raf.gRPC.TransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<raf.gRPC.CompanyTransactionsRequest,
      raf.gRPC.TransactionResponse> getGetCompanyTransactionsForDateMethod() {
    io.grpc.MethodDescriptor<raf.gRPC.CompanyTransactionsRequest, raf.gRPC.TransactionResponse> getGetCompanyTransactionsForDateMethod;
    if ((getGetCompanyTransactionsForDateMethod = NasdaqServiceGrpc.getGetCompanyTransactionsForDateMethod) == null) {
      synchronized (NasdaqServiceGrpc.class) {
        if ((getGetCompanyTransactionsForDateMethod = NasdaqServiceGrpc.getGetCompanyTransactionsForDateMethod) == null) {
          NasdaqServiceGrpc.getGetCompanyTransactionsForDateMethod = getGetCompanyTransactionsForDateMethod =
              io.grpc.MethodDescriptor.<raf.gRPC.CompanyTransactionsRequest, raf.gRPC.TransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getCompanyTransactionsForDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.CompanyTransactionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.TransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NasdaqServiceMethodDescriptorSupplier("getCompanyTransactionsForDate"))
              .build();
        }
      }
    }
    return getGetCompanyTransactionsForDateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<raf.gRPC.OrderRequest,
      raf.gRPC.OrderResponse> getOrderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "order",
      requestType = raf.gRPC.OrderRequest.class,
      responseType = raf.gRPC.OrderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<raf.gRPC.OrderRequest,
      raf.gRPC.OrderResponse> getOrderMethod() {
    io.grpc.MethodDescriptor<raf.gRPC.OrderRequest, raf.gRPC.OrderResponse> getOrderMethod;
    if ((getOrderMethod = NasdaqServiceGrpc.getOrderMethod) == null) {
      synchronized (NasdaqServiceGrpc.class) {
        if ((getOrderMethod = NasdaqServiceGrpc.getOrderMethod) == null) {
          NasdaqServiceGrpc.getOrderMethod = getOrderMethod =
              io.grpc.MethodDescriptor.<raf.gRPC.OrderRequest, raf.gRPC.OrderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "order"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.OrderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  raf.gRPC.OrderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NasdaqServiceMethodDescriptorSupplier("order"))
              .build();
        }
      }
    }
    return getOrderMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NasdaqServiceStub newStub(io.grpc.Channel channel) {
    return new NasdaqServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NasdaqServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new NasdaqServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NasdaqServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new NasdaqServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class NasdaqServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getAllCompanies(raf.gRPC.Empty request,
        io.grpc.stub.StreamObserver<raf.gRPC.GeneralCompanyInfo> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllCompaniesMethod(), responseObserver);
    }

    /**
     */
    public void ask(raf.gRPC.AskOrBidRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAskMethod(), responseObserver);
    }

    /**
     */
    public void bid(raf.gRPC.AskOrBidRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getBidMethod(), responseObserver);
    }

    /**
     */
    public void getCompanyTransactionsForDate(raf.gRPC.CompanyTransactionsRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.TransactionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetCompanyTransactionsForDateMethod(), responseObserver);
    }

    /**
     */
    public void order(raf.gRPC.OrderRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.OrderResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getOrderMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetAllCompaniesMethod(),
            asyncServerStreamingCall(
              new MethodHandlers<
                raf.gRPC.Empty,
                raf.gRPC.GeneralCompanyInfo>(
                  this, METHODID_GET_ALL_COMPANIES)))
          .addMethod(
            getAskMethod(),
            asyncServerStreamingCall(
              new MethodHandlers<
                raf.gRPC.AskOrBidRequest,
                raf.gRPC.AskOrBidOfferResponse>(
                  this, METHODID_ASK)))
          .addMethod(
            getBidMethod(),
            asyncServerStreamingCall(
              new MethodHandlers<
                raf.gRPC.AskOrBidRequest,
                raf.gRPC.AskOrBidOfferResponse>(
                  this, METHODID_BID)))
          .addMethod(
            getGetCompanyTransactionsForDateMethod(),
            asyncServerStreamingCall(
              new MethodHandlers<
                raf.gRPC.CompanyTransactionsRequest,
                raf.gRPC.TransactionResponse>(
                  this, METHODID_GET_COMPANY_TRANSACTIONS_FOR_DATE)))
          .addMethod(
            getOrderMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                raf.gRPC.OrderRequest,
                raf.gRPC.OrderResponse>(
                  this, METHODID_ORDER)))
          .build();
    }
  }

  /**
   */
  public static final class NasdaqServiceStub extends io.grpc.stub.AbstractStub<NasdaqServiceStub> {
    private NasdaqServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NasdaqServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NasdaqServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NasdaqServiceStub(channel, callOptions);
    }

    /**
     */
    public void getAllCompanies(raf.gRPC.Empty request,
        io.grpc.stub.StreamObserver<raf.gRPC.GeneralCompanyInfo> responseObserver) {
      asyncServerStreamingCall(
          getChannel().newCall(getGetAllCompaniesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ask(raf.gRPC.AskOrBidRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse> responseObserver) {
      asyncServerStreamingCall(
          getChannel().newCall(getAskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void bid(raf.gRPC.AskOrBidRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse> responseObserver) {
      asyncServerStreamingCall(
          getChannel().newCall(getBidMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCompanyTransactionsForDate(raf.gRPC.CompanyTransactionsRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.TransactionResponse> responseObserver) {
      asyncServerStreamingCall(
          getChannel().newCall(getGetCompanyTransactionsForDateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void order(raf.gRPC.OrderRequest request,
        io.grpc.stub.StreamObserver<raf.gRPC.OrderResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getOrderMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class NasdaqServiceBlockingStub extends io.grpc.stub.AbstractStub<NasdaqServiceBlockingStub> {
    private NasdaqServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NasdaqServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NasdaqServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NasdaqServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<raf.gRPC.GeneralCompanyInfo> getAllCompanies(
        raf.gRPC.Empty request) {
      return blockingServerStreamingCall(
          getChannel(), getGetAllCompaniesMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<raf.gRPC.AskOrBidOfferResponse> ask(
        raf.gRPC.AskOrBidRequest request) {
      return blockingServerStreamingCall(
          getChannel(), getAskMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<raf.gRPC.AskOrBidOfferResponse> bid(
        raf.gRPC.AskOrBidRequest request) {
      return blockingServerStreamingCall(
          getChannel(), getBidMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<raf.gRPC.TransactionResponse> getCompanyTransactionsForDate(
        raf.gRPC.CompanyTransactionsRequest request) {
      return blockingServerStreamingCall(
          getChannel(), getGetCompanyTransactionsForDateMethod(), getCallOptions(), request);
    }

    /**
     */
    public raf.gRPC.OrderResponse order(raf.gRPC.OrderRequest request) {
      return blockingUnaryCall(
          getChannel(), getOrderMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class NasdaqServiceFutureStub extends io.grpc.stub.AbstractStub<NasdaqServiceFutureStub> {
    private NasdaqServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NasdaqServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NasdaqServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NasdaqServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<raf.gRPC.OrderResponse> order(
        raf.gRPC.OrderRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getOrderMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ALL_COMPANIES = 0;
  private static final int METHODID_ASK = 1;
  private static final int METHODID_BID = 2;
  private static final int METHODID_GET_COMPANY_TRANSACTIONS_FOR_DATE = 3;
  private static final int METHODID_ORDER = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final NasdaqServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(NasdaqServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_ALL_COMPANIES:
          serviceImpl.getAllCompanies((raf.gRPC.Empty) request,
              (io.grpc.stub.StreamObserver<raf.gRPC.GeneralCompanyInfo>) responseObserver);
          break;
        case METHODID_ASK:
          serviceImpl.ask((raf.gRPC.AskOrBidRequest) request,
              (io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse>) responseObserver);
          break;
        case METHODID_BID:
          serviceImpl.bid((raf.gRPC.AskOrBidRequest) request,
              (io.grpc.stub.StreamObserver<raf.gRPC.AskOrBidOfferResponse>) responseObserver);
          break;
        case METHODID_GET_COMPANY_TRANSACTIONS_FOR_DATE:
          serviceImpl.getCompanyTransactionsForDate((raf.gRPC.CompanyTransactionsRequest) request,
              (io.grpc.stub.StreamObserver<raf.gRPC.TransactionResponse>) responseObserver);
          break;
        case METHODID_ORDER:
          serviceImpl.order((raf.gRPC.OrderRequest) request,
              (io.grpc.stub.StreamObserver<raf.gRPC.OrderResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class NasdaqServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NasdaqServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return raf.gRPC.Nasdaq.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NasdaqService");
    }
  }

  private static final class NasdaqServiceFileDescriptorSupplier
      extends NasdaqServiceBaseDescriptorSupplier {
    NasdaqServiceFileDescriptorSupplier() {}
  }

  private static final class NasdaqServiceMethodDescriptorSupplier
      extends NasdaqServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NasdaqServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (NasdaqServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NasdaqServiceFileDescriptorSupplier())
              .addMethod(getGetAllCompaniesMethod())
              .addMethod(getAskMethod())
              .addMethod(getBidMethod())
              .addMethod(getGetCompanyTransactionsForDateMethod())
              .addMethod(getOrderMethod())
              .build();
        }
      }
    }
    return result;
  }
}
