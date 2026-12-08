package server.network;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class StreamingServer {

    private static final int PORT = 5000;

    public void start() {

        // Εκκίνηση του server και δέσμευση της θύρας 5000
        System.out.println("Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            // Ο server τρέχει συνεχώς και περιμένει συνδέσεις από clients
            while (true) {

                // Μόλις συνδεθεί client, δημιουργείται νέο socket
                Socket client = serverSocket.accept();
                
                // Κάθε client εξυπηρετείται σε ξεχωριστό thread ώστε να υποστηρίζονται πολλοί clients ταυτόχρονα 
                new Thread(new ClientHandler(client)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}