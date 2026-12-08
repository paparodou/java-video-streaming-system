package server.main;

import server.gui.ServerGUI;
import server.library.VideoLibrary;
import server.model.VideoFile;
import server.network.ServerContext;
import server.network.StreamingServer;
import server.service.FFmpegService;
import server.utils.VideoParser;

import java.io.File;
import java.util.*;

public class ServerMain {

    private static ServerGUI gui;

    public static void main(String[] args) {

        gui = new ServerGUI();

        gui.setStatus("Server running...");
        gui.log("Server starting...");

        // Δημιουργία αρχικής video library από τα αρχεία του φακέλου videos
        VideoLibrary library = buildLibrary();
        
        // Αποθήκευση library στο ServerContext
        ServerContext.setLibrary(library);

        // Εμφάνιση library στο GUI
        gui.setLibrary(libraryToString(library));

        gui.log("Initial video library loaded");

        // Έλεγχει αν λείπουν formats
        gui.log("Checking missing files...");

        // Δημιουργία missing αρχείων μέσω ffmpeg
        generateMissingFiles(library);

        // Νεα library
        library = buildLibrary();
        ServerContext.setLibrary(library);

        gui.setLibrary(libraryToString(library));

        gui.log("New video library generated");

        gui.setStatus("Server Ready");

        // Εκκίνηση streaming server σε ξεχωριστό thread
        new Thread(() -> new StreamingServer().start()).start();

        gui.log("Streaming server started");
    }

    private static VideoLibrary buildLibrary() {

        File folder = new File("videos");
        
        // Λίστα αρχείων φακέλου
        File[] files = folder.listFiles();

        // Δημιουργία κενής library
        VideoLibrary library = new VideoLibrary();

        if (files != null) {
            for (File file : files) {
                // Μετατροπή αρχείων σε objects
                VideoFile video = VideoParser.parse(file);
                if (video != null) {
                    // Προσθήκη
                    library.addVideo(video);
                }
            }
        }

        return library;
    }

    // Μετατροπή της βιβλιοθήκης σε String ώστε να εμφανιστεί στο GUI
    private static String libraryToString(VideoLibrary library) {

        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, List<VideoFile>> entry : library.getMovies().entrySet()) {

            sb.append("MOVIE: ").append(entry.getKey()).append("\n");

            for (VideoFile v : entry.getValue()) {
                sb.append("  -> ")
                        .append(v.getResolution())
                        .append("p.")
                        .append(v.getFormat())
                        .append("\n");
            }
        }

        return sb.toString();
    }

    // Δημιουργία missing video files
    private static void generateMissingFiles(VideoLibrary library) {

        for (Map.Entry<String, List<VideoFile>> entry : library.getMovies().entrySet()) {

            List<VideoFile> existing = entry.getValue();

            // Set με υπάρχοντα formats/resolutions
            Set<String> existingSet = new HashSet<>();

            int maxRes = 0;

            // Καταγραφή υπαρχόντων αρχείων
            for (VideoFile v : existing) {
                
                existingSet.add(v.getResolution() + "p." + v.getFormat());
                
                maxRes = Math.max(maxRes, v.getResolution());
                
            }

            int[] RES = {240, 360, 480, 720};
            
            String[] FORMATS = {"mkv", "mp4", "avi"};

            // / Για κάθε format/resolution
            for (String format : FORMATS) {
                for (int res : RES) {

                    // Δεν δημιουργούμε μεγαλύτερη ανάλυση από την αρχική
                    if (res > maxRes) continue;

                    String key = res + "p." + format;

                    // Αν λείπει το αρχείο
                    if (!existingSet.contains(key)) {

                        gui.log("Generating: " + key);

                        // Επιλογή source video
                        VideoFile source = existing.get(0);

                        // Δημιουργία αρχείου μέσω ffmpeg
                        FFmpegService.encodeVideo(source, res, format);
                    }
                }
            }
        }
    }
}