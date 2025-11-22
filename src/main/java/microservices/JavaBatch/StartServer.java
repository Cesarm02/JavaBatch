package microservices.JavaBatch;

import io.helidon.microprofile.server.Server;

public class StartServer {

    public static void main(String[] args) {
        Server server = startServer();
    }

    static Server startServer(){
        return Server.create().start();
    }

}
