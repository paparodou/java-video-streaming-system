package client.service;

public class ProtocolSelector {

    // Επιλογή πρωτοκόλλου ανάλογα με speed και resolution
    public static String select(double speed, int resolution) {

        if (resolution <= 240) return "TCP";

        if (resolution <= 480) return "UDP";

        return "UDP";
    }
}