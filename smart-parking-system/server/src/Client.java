//version 1.0 Authors Said, Abbe,Mustafa
//Version 2.0 Authors Ali, Bilal, Said

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.sql.Timestamp;

/**
 * handles communication between a server and a client using a socket connection.
 * It allows receiving and sending messages through input and output streams.
 *
 * @author Said, Abbe,Mustafa
 * @version 1.0
 *
 * @edited Ali, Bilal, Said
 * @version 2.0
 *
 * @edited Danish, Bilal
 * @version 3.0
 */

public class Client {

    private final Socket clientSocket;
    private BufferedReader clientReader;
    private PrintWriter clientSender;

    /**
     * Constructor with the given socket.
     *
     * @param socket the socket connected to the client
     *
     * @author Said, Abbe,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public Client(Socket socket) {
        clientSocket = socket;
        try {
            clientReader = new BufferedReader( new InputStreamReader(clientSocket.getInputStream()));
            clientSender = new PrintWriter(clientSocket.getOutputStream(), true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads a message from the client.
     *
     * @return the received message as a String, or null if an error occurred
     *
     * @author Said, Abdulmajid ,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public String getMessage() {
        try {
            String message = clientReader.readLine();
            System.out.println(new Timestamp(System.currentTimeMillis()) + " :Received message: " + message);
            return message;
        } catch (IOException e) {
            System.out.println("Error in reading message");
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Sends a message to the client.
     *
     * @param message the message to send
     *
     * @author Said, Abdulmajid,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public void sendMessage(String message) {
        try {
            clientSender.println(message);
            System.out.println(new Timestamp(System.currentTimeMillis()) + " :Sent: " + message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Closes the connection with the client.
     *
     * @author Said, Abdulmajid,Mustafa
     * @edited Ali, Bilal, Said
     * @edited Danish, Bilal
     */
    public void closeConnection() {
        try {
            clientSocket.close();
        } catch (IOException e) {
            System.out.println("Error closing connection");
            e.printStackTrace();
        }
    }
}