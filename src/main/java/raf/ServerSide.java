package raf;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import raf.tasks.HourlyTask;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.Timer;

public class ServerSide {

    public static ZonedDateTime currentDateTime = ZonedDateTime.now();

    public static void main(String[] args) throws IOException, InterruptedException {

        KryoNetServer kryoNetServer = new KryoNetServer(7777);
        NasdaqService service = new NasdaqService(kryoNetServer);
        NasdaqGrpcServer nasdaqGrpcServer = new NasdaqGrpcServer(service);


        Server server = ServerBuilder
                .forPort(1337)
                .addService(nasdaqGrpcServer).build();

        server.start();
        kryoNetServer.start();

        scheduleHourlyTask(service, kryoNetServer);

        server.awaitTermination();

    }

    private static void scheduleHourlyTask(NasdaqService service, KryoNetServer kryoNetServer) {

        Timer timer = new Timer();
        timer.schedule(new HourlyTask(service, kryoNetServer), 0, 180000);

    }


}
