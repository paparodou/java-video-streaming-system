package server.network;

import server.library.VideoLibrary;
import server.model.VideoFile;
import server.service.BitrateTable;
import server.streaming.ProtocolFactory;
import server.streaming.StreamingProtocol;

import java.io.*;
import java.net.Socket;
import java.util.List;
import java.util.Map;

public class ClientHandler implements Runnable {

    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {

            // Ο server λαμβάνει request πχ. speed=5, format=mkv
            String request = in.readLine();

            // Εξαγωγή speed
            double speed = extractSpeed(request);
            
            // Εξαγωγή format
            String format = extractFormat(request);

            // Υπολογισμός μέγιστης ανάλυσης που υποστηρίζεται από το bandwidth
            int maxResolution = BitrateTable.getMaxResolution(speed);

            // Παίρνουμε τη video library
            VideoLibrary library = ServerContext.getLibrary();
            
            // Δημιουργία λίστας συμβατών βίντεο
            String response = buildResponse(library, maxResolution, format);

            // Αποστολή λίστας στον client
            out.println(response);

            String selection = in.readLine();
            String selectedFile = selection.split("=")[1];

            // Ο client ενημερώνει ότι είναι έτοιμος να ξεκινήσει streaming
            String readySignal = in.readLine();
            if (!"READY_TO_STREAM".equals(readySignal)) {
                return;
            }

            // Ο client στέλνει πρωτόκολλο
            String protocol = in.readLine();

            // Δημιουργείται το κατάλληλο streaming handler ανάλογα με το protocol
            StreamingProtocol handler = ProtocolFactory.create(protocol);

            // Στο TCP περιμένουμε λίγο πριν ενημερώσουμε τον client
            // Αυτό γίνεται ώστε το ffmpeg stream να έχει ξεκινήσει πριν ανοίξει το ffplay
            if ("TCP".equalsIgnoreCase(protocol)) {

                // Εκκίνηση stream
                Process process = handler.startStream(selectedFile);

                Thread.sleep(300);

                // Ενημέρωση client ότι το stream είναι έτοιμο
                out.println("READY");
                out.flush();

            } else {

                // UDP: ενημερώνουμε αμέσως
                out.println("READY");
                out.flush();

                handler.startStream(selectedFile);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Εξαγωγή speed από request
    private double extractSpeed(String request) {
        return Double.parseDouble(request.split(",")[0].split("=")[1]);
    }

    // Εξαγωγή format από request
    private String extractFormat(String request) {
        return request.split(",")[1].split("=")[1];
    }

    // Δημιουργία λίστας βίντεο που είναι συμβατά με το bandwidth του client και το format που επέλεξε
    private String buildResponse(VideoLibrary library, int maxRes, String format) {

    StringBuilder sb = new StringBuilder();

    // Για κάθε ταινία
    for (Map.Entry<String, List<VideoFile>> entry : library.getMovies().entrySet()) {

        // Για κάθε έκδοση βίντεο
        for (VideoFile v : entry.getValue()) {

            // Ελέγχουμε σωστό format
            // resolution <= max resolution
            if (v.getFormat().equals(format)
                    && v.getResolution() <= maxRes) {

                // Προσθήκη στη λίστα
                sb.append(v.getMovieName())
                        .append("-")
                        .append(v.getResolution())
                        .append("p.")
                        .append(v.getFormat())
                        .append(",");
            }
        }
    }

    // Αφαίρεση τελευταίου comma
    if (sb.length() > 0) sb.setLength(sb.length() - 1);

    return sb.toString();
}
}