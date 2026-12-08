package client.main;

import client.gui.ClientGUI;
import client.service.SpeedTestService;

import java.io.*;
import java.net.Socket;

public class ClientMain {

    public static void main(String[] args) {

        ClientGUI gui = new ClientGUI();

        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            gui.log("Connecting to server...");
            
            // Speed test
            int speed = SpeedTestService.measureMbps();
            gui.setSpeed(speed);
            gui.log("Speed detected: " + speed + " Mbps");

            // Παίρνουμε το format που επέλεξε ο χρήστης
            String format = (String) gui.formatBox.getSelectedItem();

            // Αποστολή speed και format στον server ώστε να φιλτράρει τα διαθέσιμα video
            out.println("speed=" + speed + ",format=" + format);

            // Διαθέσιμα video
            String response = in.readLine();

            // Αν δεν επιστράφηκαν video εμφανίζεται μήνυμα λάθους
            if (response == null || response.isEmpty()) {
                gui.log("No videos received");
                return;
            }

            // Διαχωρισμός των video με βάση το comma
            String[] videos = response.split(",");
            gui.setVideos(videos);

            gui.log("Video list loaded");
            
            // Κουμπί PLAY
            gui.playBtn.addActionListener(e -> {

                new Thread(() -> {

                    try {
                        String selected = gui.videoList.getSelectedValue();

                        if (selected == null) {
                            gui.log("Select a video first");
                            return;
                        }

                        String protocol = (String) gui.protocolBox.getSelectedItem();

                        // Αυτόματη επιλογή πρωτοκόλλου
                        if ("AUTO".equals(protocol)) {
                            protocol = autoProtocol(selected);
                        }

                        gui.log("Selected: " + selected);
                        gui.log("Protocol: " + protocol);

                        out.println("SELECT=" + selected);
                        out.println("READY_TO_STREAM");
                        out.println(protocol);

                        // Περίμενε τον server
                        String ready = in.readLine();

                        if (!"READY".equals(ready)) {
                            gui.log("Server refused stream");
                            return;
                        }

                        gui.log("Streaming started");

                        play(protocol);

                    } catch (Exception ex) {
                        gui.log("Error: " + ex.getMessage());
                        ex.printStackTrace();
                    }

                }).start();
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Μέθοδος αυτόματης επιλογής πρωτοκόλλου με βάση την ανάλυση
    private static String autoProtocol(String file) {

        int res = extractResolution(file);

        if (res == 240) return "TCP";
        if (res == 360 || res == 480) return "UDP";
        return "UDP";
    }

    // Μέθοδος που εξάγει την ανάλυση από το όνομα αρχείου
    private static int extractResolution(String file) {
        try {
            return Integer.parseInt(file.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            
            // fallback
            return 360;
        }
    }

    // Ξεκινάει το ffplay για λήψη και αναπαραγωγή stream
    private static void play(String protocol) throws IOException {

    ProcessBuilder pb;

    // TCP streaming    
    if ("TCP".equalsIgnoreCase(protocol)) {

        pb = new ProcessBuilder(
                
                // ffplay player
                "ffplay",
                
                // μειώνει buffering
                "-fflags", "nobuffer",
                
                // low latency
                "-flags", "low_delay",
                
                // drop frames σε περίπτωση καθυστέρησης
                "-framedrop",
                
                // το παράθυρο του video παραμένει στο πάνω layer
                "-alwaysontop",
                
                "tcp://127.0.0.1:5002"
                
        );

    } else {

        // UDP streaming
        pb = new ProcessBuilder(
               
                "ffplay",
                "-fflags", "nobuffer",
                "-flags", "low_delay",
                "-framedrop",
                "-alwaysontop",
                "udp://127.0.0.1:5001"
                
        );
    }

    // Εκκίνηση ffplay
    Process p = pb.start();

    // log ffplay output (χρησιμοποιήθηκε για debugging)
    new Thread(() -> {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getErrorStream()))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("[FFPLAY] " + line);
            }

        } catch (Exception ignored) { } }).start();
    }
}