package server.streaming;

import java.io.IOException;

public class TcpStreamingProtocol implements StreamingProtocol {

    @Override
    public Process startStream(String file) {
        
        try {
            
            ProcessBuilder pb = new ProcessBuilder(
                    
                    "ffmpeg",
                    "-re",
                    "-i", "videos/" + file,

                    "-fflags", "nobuffer",
                    "-flags", "low_delay",
                    "-max_delay", "0",
                    "-avioflags", "direct",

                    "-c:v", "libx264",
                    "-preset", "ultrafast",
                    "-tune", "zerolatency",
                    "-g", "30",

                    "-c:a", "aac",
                    "-b:a", "96k",

                    "-f", "mpegts",

                    "tcp://0.0.0.0:5002?listen=1"
            );

            pb.inheritIO();
            return pb.start();
        
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}