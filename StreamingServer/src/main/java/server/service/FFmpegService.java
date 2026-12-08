package server.service;

import com.github.kokorin.jaffree.ffmpeg.FFmpeg;
import com.github.kokorin.jaffree.ffmpeg.UrlInput;
import com.github.kokorin.jaffree.ffmpeg.UrlOutput;
import server.model.VideoFile;

import java.io.File;

// Χρήση FFmpeg για μετατροπή βίντεο σε διαφορετικές αναλύσεις και formats
public class FFmpegService {

    public static File encodeVideo(
            VideoFile source,
            int targetResolution,
            String format
    ) {
        try {

            String inputPath = source.getPath();

            // Δημιουργία νέου αρχείου εξόδου
            File output = new File(
                    "videos",
                    source.getMovieName() + "-" + targetResolution + "p." + format
            );

            // Αν υπάρχει ήδη δεν το ξαναδημιουργούμε
            if (output.exists()) {
                return output;
            }

            // Εκτέλεση FFmpeg
            FFmpeg.atPath()
                    .addInput(
                            UrlInput.fromPath(new File(inputPath).toPath())
                    )
                    .addOutput(
                            UrlOutput.toPath(output.toPath())
                                    .addArguments("-vf", "scale=-2:" + targetResolution)
                                    .addArguments("-c:v", "libx264")
                                    .addArguments("-preset", "fast")
                                    .addArguments("-c:a", "aac")
                    )
                    .execute();

            return output;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}