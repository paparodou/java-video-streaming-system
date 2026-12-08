package server.network;

import server.library.VideoLibrary;

public class ServerContext {

    private static VideoLibrary library;

    public static void setLibrary(VideoLibrary lib) {
        library = lib;
    }

    public static VideoLibrary getLibrary() {
        return library;
    }
}