package server.streaming;

// Μηχανισμός για επιλογή πρωτοκόλλου
public class ProtocolFactory {

    public static StreamingProtocol create(String protocol) {

        if (protocol == null) {
            return new UdpStreamingProtocol();
        }

        switch (protocol.toUpperCase()) {

            case "TCP":
                return new TcpStreamingProtocol();

            case "UDP":
            default:
                return new UdpStreamingProtocol();
        }
    }
}