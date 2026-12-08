package client.service;

import java.io.InputStream;
import java.net.URL;

public class SpeedTestService {

    // Εκτελεί download test 5 δευτερολέπτων και υπολογίζει Mbps
    public static int measureMbps() {

        try {
            
            // Χρόνος έναρξης test
            long start = System.currentTimeMillis();
            
            // Μετρητής συνολικών bytes
            long bytes = 0;

            // Test αρχείο από internet
            URL url = new URL("https://proof.ovh.net/files/10Mb.dat");
            
            // Άνοιγμα stream
            InputStream in = url.openStream();

            // Buffer για αποδοτικό download
            byte[] buffer = new byte[8192];

            // Download μόνο για 5 sec
            while (System.currentTimeMillis() - start < 5000) {
                
                int read = in.read(buffer);
                
                // Τέλος αρχείου.
                if (read == -1) break;
                // Προσθήκη bytes
                
                bytes += read;
                
            }

            in.close();

            double seconds = 5.0;
            
            // Μετατροπή bytes σε megabits
            double megabits = (bytes * 8.0) / 1_000_000;
            
            double speed = megabits / seconds;

            return (int) speed;

        } catch (Exception e) {
            e.printStackTrace();
            
            // fallback
            return 5;
        }
    }
}