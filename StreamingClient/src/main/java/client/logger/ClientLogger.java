package client.logger;

import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class ClientLogger {

    public static final Logger logger = Logger.getLogger("ClientLogger");

    // Εκτελείται μία φορά όταν φορτώνεται η κλάση
    static {

        try {

            // FileHandler: Δημιουργεί/ανοίγει το αρχείο client.log
            FileHandler fh = new FileHandler("client.log", true);

            fh.setFormatter(new SimpleFormatter());

            // Συνδέουμε το FileHandler με τον logger
            logger.addHandler(fh);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}