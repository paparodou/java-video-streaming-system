# Java Video Streaming System

A Java-based client-server video streaming application that supports TCP and UDP transmission, adaptive video quality selection based on network bandwidth, multithreaded client handling, and automatic video transcoding using FFmpeg.

## Overview

This project implements a video streaming system consisting of two independent Maven applications:

- **Streaming Client:** Measures available network bandwidth, displays available videos and supported resolutions, allows protocol selection, and plays video streams using FFplay.
- **Streaming Server:** Manages the video library, handles client connections, selects suitable video qualities based on client bandwidth, and streams video content over TCP or UDP.

The application combines network programming, multimedia processing, client-server communication, and graphical user interfaces.

## Key Features

- **Client-Server Architecture:** Separate Java applications for the streaming client and server.
- **Bandwidth Measurement:** The client performs a 5-second download speed test to estimate available bandwidth in Mbps.
- **Adaptive Video Quality Selection:** The server filters available video resolutions according to the client's measured network speed.
- **Automatic Video Transcoding:** Missing video formats and resolutions are generated using FFmpeg.
- **TCP and UDP Streaming:** Supports both transmission protocols, with manual or automatic protocol selection.
- **Multithreading:** Uses a separate thread to handle each client connection.
- **Graphical User Interfaces:** Dedicated GUIs for the client and server.
- **Logging:** Provides client-side and server-side operational logs.

## System Architecture

### Streaming Client

The client application is responsible for:

- Establishing a connection with the server.
- Performing a network speed test.
- Displaying available videos and supported resolutions.
- Allowing users to select the desired video format and streaming protocol.
- Launching FFplay to play the received video stream.

### Streaming Server

The server application is responsible for:

- Managing the local video library.
- Checking for missing video formats and resolutions.
- Generating missing video files using FFmpeg.
- Accepting and handling client connections.
- Filtering available video qualities based on client bandwidth.
- Transmitting video streams over TCP or UDP.

## Adaptive Video Quality Selection

The server uses a bitrate table to determine which video resolutions are suitable for the client's available bandwidth.

Example bandwidth thresholds:

| Available Bandwidth | Maximum Resolution |
| ------------------- | ------------------ |
| 2 Mbps              | Up to 480p         |
| 5 Mbps              | Up to 1080p        |

The client receives only the video resolutions supported by its measured network bandwidth.

## Streaming Protocol Selection

The system supports TCP and UDP streaming.

Users can manually select the transmission protocol or allow the application to choose automatically.

The automatic protocol selection rules are:

| Video Resolution | Automatically Selected Protocol |
| ---------------- | ------------------------------- |
| 240p             | TCP                             |
| 360p             | UDP                             |
| 480p             | UDP                             |
| 720p             | UDP                             |
| 1080p            | UDP                             |

Manual protocol selection overrides the automatic selection rules.

## Multithreading

The server uses a multithreaded architecture, creating a separate thread to handle each connected client.

However, fully independent simultaneous video streams are limited by the use of fixed ports for each protocol. Supporting independent concurrent streaming sessions would require dynamic port allocation for each client session.

## Synchronization and Streaming Performance

Several implementation challenges were addressed during development:

- **Client-Server Synchronization:** A READY / READY_TO_STREAM handshake mechanism was introduced to ensure that the client and server are synchronized before video transmission begins.
- **UDP Streaming Latency:** Low-latency FFmpeg options were used to improve playback responsiveness, including `nobuffer`, `low_delay`, `ultrafast`, and `zerolatency`.

## Project Structure

The repository contains two independent Maven projects:

```text
java-video-streaming-system/
│
├── streamingclient/
│   ├── src/
│   ├── pom.xml
│   └── nbactions.xml
│
├── streamingserver/
│   ├── src/
│   ├── pom.xml
│   └── nbactions.xml
│
├── .gitignore
├── .gitattributes
└── README.md
```

Each application contains its own source code, organized into Java packages.

### Client Packages

- `client.gui` - Client graphical user interface.
- `client.main` - Client application entry point.
- `client.service` - Bandwidth measurement and protocol selection services.
- `client.logger` - Client logging functionality.

### Server Packages

- `server.gui` - Server graphical user interface.
- `server.main` - Server application entry point.
- `server.network` - Socket management and client connection handling.
- `server.streaming` - TCP and UDP streaming implementations.
- `server.service` - Bitrate table and FFmpeg transcoding services.
- `server.library` - Video library management.
- `server.model` - Video file data model.
- `server.utils` - Video parsing utilities.
- `server.logger` - Server logging functionality.

## Technologies Used

- Java
- Maven
- TCP/IP and UDP
- Java Sockets and ServerSockets
- Multithreading
- FFmpeg
- FFplay
- JSON (if used by the application)
- NetBeans IDE

## Requirements

To run the application, the following are required:

- Java Development Kit (JDK).
- Apache Maven.
- FFmpeg and FFplay installed and accessible through the system PATH.
- A local video library containing compatible video files.

## Video Library

Original video files are not included in this repository due to file size and copyright considerations.

The server uses a local `videos/` directory to manage its video library. Users must provide their own video files in this directory before running the streaming application.

The server checks for the required formats and resolutions and generates missing versions using FFmpeg.

## Running the Applications

The client and server are maintained as separate Maven projects.

Build each application from its respective directory:

```bash
cd streamingserver
mvn clean package
```

```bash
cd streamingclient
mvn clean package
```

The server should be started before connecting the client.

**Note:** The exact execution configuration may depend on the main classes and Maven plugins defined in each `pom.xml`.

## Limitations and Future Improvements

The following features were not implemented and could be considered for future development:

- RTP over UDP support.
- Load balancing.
- SSL/TLS encryption.
- Client-side recording of streamed videos.
- Dynamic port allocation for independent simultaneous streaming sessions.

## Project Context

Developed as part of a university academic project focused on computer networks, client-server communication, and multimedia streaming systems.