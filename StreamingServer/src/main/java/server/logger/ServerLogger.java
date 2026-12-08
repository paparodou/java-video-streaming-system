package server.logger;

import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class ServerLogger {

    // Δημιουργία Logger για τον server
    public static final Logger logger =
            Logger.getLogger("ServerLogger");

    static {

        try {

            // FileHandler: δημιουργεί ή ανοίγει το αρχείο server.log
            FileHandler fh = new FileHandler("server.log",true);

            fh.setFormatter(new SimpleFormatter());

            // Σύνδεση handler με logger
            logger.addHandler(fh);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}