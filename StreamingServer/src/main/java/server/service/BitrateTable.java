package server.service;

// Πίνακας αντιστοίχισης ταχύτητας σύνδεσης (Mbps) με μέγιστη υποστηριζόμενη ανάλυση βίντεο
public class BitrateTable {

    public static int getMaxResolution(double mbps) {

        if (mbps >= 4.5) return 1080;
        if (mbps >= 2.5) return 720;
        if (mbps >= 2.0) return 480;
        if (mbps >= 1.0) return 360;

        return 240;
    }
}