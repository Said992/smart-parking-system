//version 1.0 Authors Said, Abbe,Mustafa
//Version 2.0 Authors Ali, Bilal, Said
//Version 3.0 Authors Danish, Bilal

import java.sql.Time;
import java.util.HashMap;
import java.io.*;
import java.net.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;


/**
 * A multi-threaded TCP server that manages client connections with heartbeat monitoring.
 *
 * This server accepts multiple client connections and routes messages between clients
 * based on a simple protocol. Each client must send periodic "still alive!" messages
 * to maintain their connection, otherwise they will be automatically disconnected after
 * a timeout period.
 *
 * Message format: "recipient;message_content"
 *
 * @author Said, Abdulmajid ,Mustafa
 * @version 1.0
 *
 * @edited Ali, Bilal, Said
 * @version 2.0
 *
 * @edited Danish, Bilal
 * @version 3.0
 */
public class Server {

    /** The main server socket for accepting client connections */
    private ServerSocket _serverSocket;

    /** Connection timeout in milliseconds */
    private final int connectionTimeOut = 6000;

    /** Map storing all connected clients, keyed by their unique name */
    HashMap<String, Client> clients = new HashMap<>();

    /**
     * Constructs and starts a new Server on the specified port.
     *
     * This constructor immediately begins listening for client connections
     * in an infinite loop. Each new client connection is handled in a separate thread.
     *
     * @param serverPort the port number on which the server should listen
     * @throws IOException if an I/O error occurs when opening the server socket
     *
     * @author Said, Abdulmajid,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public Server(int serverPort) throws IOException {
        _serverSocket = new ServerSocket(serverPort);

        while (true) {
            System.out.println("Waiting for a client on port " + serverPort);
            Socket clientSocket = _serverSocket.accept();
            Client Client = new Client(clientSocket);
            String name = Client.getMessage();
            clients.put(name, Client);

            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    listen(Client, name);
                }
            });
            thread.start();
        }
    }

    /**
     * Listens for messages from a specific client and handles message routing.
     *
     * This method runs in a separate thread for each client connection. It monitors
     * for heartbeat messages "still alive!" to keep the connection active, and routes
     * other messages to their intended recipients.
     *
     * @param testClient the Client object representing the connected client
     * @param name the unique identifier/name of the client
     *
     * @author Said, Abdulmajid,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public void listen(Client testClient, String name) {
        try {
            // The time at which last 'still alive!' message was sent
            AtomicLong lastAliveSent = new AtomicLong(System.currentTimeMillis());

            // Controls the state of the message while loop
            AtomicBoolean running = new AtomicBoolean(true);

            // keeps the connection alive as long as the client is sending 'still alive!'
            // if no 'still alive!' was sent in x ms, close the connection
            ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
            Runnable testRunnable = new Runnable() {
                public void run() {
                    if (lastAliveSent.get() + connectionTimeOut < System.currentTimeMillis()) {
                        disconnect(name, executor, running);
                    }
                }
            };
            executor.scheduleAtFixedRate(testRunnable, 5, 2, TimeUnit.SECONDS);

            while (running.get()) {
                String message = testClient.getMessage();

                // checking if message is valid
                if(message == null || message.isBlank()) {
                    disconnect(name, executor, running);
                    return;
                }

                if (message.compareToIgnoreCase("still alive!") == 0) {
                    lastAliveSent.set(System.currentTimeMillis());
                    continue;
                }

                String[] content = message.split(";");
                if(content.length != 2) {
                    continue;
                }

                // sending message
                if (clients.containsKey(content[0])) {
                    clients.get(content[0]).sendMessage(content[1]);
                }
                else {
                    System.out.println("Client " + content[0] + " not found");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Disconnects a client and cleans up associated resources.
     *
     * @param clientId the unique identifier of the client to disconnect
     * @param executor the ScheduledExecutorService associated with this client's heartbeat monitoring
     * @param running the AtomicBoolean flag controlling the client's message loop
     *
     * @author Said, Abdulmajid,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public void disconnect(String clientId, ScheduledExecutorService executor, AtomicBoolean running) {
        if (!running.get()) {
            return;
        }
        running.set(false);

        if (clients.containsKey(clientId)) {
            clients.get(clientId).closeConnection();
            clients.remove(clientId);
        }
        executor.shutdown();

        System.out.println("Client: " + clientId + " has disconnected");
    }
}