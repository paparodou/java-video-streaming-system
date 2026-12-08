package server.library;

import server.model.VideoFile;

import java.util.*;

public class VideoLibrary {

    // Map που αποθηκεύει όλα τα video
    // KEY: όνομα ταινίας
    // VALUE: λίστα με όλες τις εκδόσεις της
    private final Map<String, List<VideoFile>>
            movies = new HashMap<>();

    // Προσθήκη νέου video στη library
    public void addVideo(VideoFile video) {

        // Αν η ταινία δεν υπάρχει ήδη στο map, δημιουργείται νέα κενή λίστα
        movies.putIfAbsent(
                video.getMovieName(),
                new ArrayList<>()
        );

        // Προσθήκη video στη λίστα της ταινίας
        movies.get(video.getMovieName())
                .add(video);
    }

    // Εκτύπωση library στην κονσόλα
    public void printLibrary() {

        // Για κάθε ταινία στο map
        for (String movieName : movies.keySet()) {

            System.out.println(
                    "\nMOVIE: " + movieName);

            // Παίρνουμε όλες τις εκδόσεις της
            List<VideoFile> videos =
                    movies.get(movieName);

            // Εκτύπωση κάθε video
            for (VideoFile video : videos) {

                System.out.println(
                        "  -> " + video);
            }
        }
    }

    // Getter για πρόσβαση στο map
    public Map<String, List<VideoFile>>
    getMovies() {

        return movies;
    }
}