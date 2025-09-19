package raf.messages;

import com.esotericsoftware.kryo.Kryo;

public class KryoUtil {

    public static void registerKryoClasses(Kryo kryo){

        kryo.register(String.class);
        kryo.register(String[].class);
        kryo.register(Login.class);
        kryo.register(InfoMessage.class);
        kryo.register(LoginResponse.class);
        kryo.register(FeedRequest.class);
        kryo.register(FeedResponse.class);


    }

}
