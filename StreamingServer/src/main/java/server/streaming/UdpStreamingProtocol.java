package server.streaming;

import java.io.IOException;

public class UdpStreamingProtocol implements StreamingProtocol {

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
                    "-muxdelay", "0",
                    "-muxpreload", "0",

                    "udp://127.0.0.1:5001?pkt_size=1316"
            );

            pb.inheritIO();
            return pb.start();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}