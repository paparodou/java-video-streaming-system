package server.utils;

import server.model.VideoFile;

import java.io.File;

// Μετατρέπει filenames σε VideoFile objects
public class VideoParser {

    public static VideoFile parse(File file) {

        // Αγνοούμε directories
        if (!file.isFile()) {
            return null;
        }

        String filename = file.getName();

        // Έλεγχος σωστής μορφής filename
        
        if (!filename.contains("-") || !filename.contains(".")) {
            System.out.println("Skipping invalid file: " + filename);
            return null;
        }

        try {

            // Διαχωρισμός ονόματος και metadata
            String[] parts = filename.split("-");

            if (parts.length < 2) {
                System.out.println("Invalid filename format: " + filename);
                return null;
            }

            String movieName = parts[0];

            String resolutionAndFormat = parts[1];

            String[] secondPart = resolutionAndFormat.split("\\.");

            if (secondPart.length < 2) {
                System.out.println("Invalid resolution/format: " + filename);
                return null;
            }

            String resolutionText = secondPart[0]; // 720p
            String format = secondPart[1]; // mkv

            int resolution = Integer.parseInt(
                    resolutionText.replace("p", "")
            );

            // Δημιουργία VideoFile object
            return new VideoFile(
                    movieName,
                    resolution,
                    format,
                    file.getAbsolutePath()
            );

        } catch (Exception e) {

            System.out.println("Error parsing file: " + filename);
            return null;
        }
    }
}