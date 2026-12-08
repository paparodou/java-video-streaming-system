package server.model;

public class VideoFile {

    // Όνομα ταινίας
    private final String movieName;

    // Ανάλυση βίντεο
    private final int resolution;

    // Format αρχείου
    private final String format;

    // Πλήρες path αρχείου
    private final String path;

    // Constructor αντικειμένου VideoFile
    public VideoFile(
            String movieName,
            int resolution,
            String format,
            String path) {

        this.movieName = movieName;
        this.resolution = resolution;
        this.format = format;
        this.path = path;
    }

    public String getMovieName() {
        return movieName;
    }

    public int getResolution() {
        return resolution;
    }

    public String getFormat() {
        return format;
    }

    public String getPath() {
        return path;
    }

    // Μετατροπή object σε String
    @Override
    public String toString() {

        return movieName + " | " +
                resolution + "p | " +
                format + " | " +
                path;
    }
}