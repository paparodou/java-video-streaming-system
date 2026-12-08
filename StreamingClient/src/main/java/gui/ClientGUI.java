package client.gui;

import javax.swing.*;
import java.awt.*;

public class ClientGUI extends JFrame {

    // JLabel που εμφανίζει την ταχύτητα download του client
    public JLabel speedLabel = new JLabel("Speed: detecting...");

    // Dropdown menu για επιλογή video format
    public JComboBox<String> formatBox = new JComboBox<>(new String[]{"mkv", "mp4", "avi"});

    // Δυναμική αποθήκευση των διαθέσιμων video
    public DefaultListModel<String> videoModel = new DefaultListModel<>();

    // Λίστα που εμφανίζει τα διαθέσιμα βίντεο στον χρήστη
    public JList<String> videoList = new JList<>(videoModel);

    // Dropdown menu επιλογής πρωτοκόλλου μετάδοσης
    public JComboBox<String> protocolBox =new JComboBox<>(new String[]{"AUTO", "TCP", "UDP"});

    // Κουμπί που ξεκινάει το streaming
    public JButton playBtn = new JButton("PLAY");

    // Περιοχή logs ώστε ο χρήστης να βλέπει τι συμβαίνει
    public JTextArea logArea = new JTextArea();

    // Constructor
    public ClientGUI() {

        setTitle("Streaming Client");

        setSize(600, 500);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        add(speedLabel, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2));

        JPanel left = new JPanel(new BorderLayout());
        
        left.add(new JLabel("Available Videos"), BorderLayout.NORTH);

        left.add(new JScrollPane(videoList), BorderLayout.CENTER);

        JPanel right = new JPanel(new GridLayout(5, 1));

        right.add(new JLabel("Format"));
        right.add(formatBox);

        right.add(new JLabel("Protocol"));
        right.add(protocolBox);

        right.add(playBtn);

        center.add(left);
        center.add(right);

        add(center, BorderLayout.CENTER);

        logArea.setEditable(false);

        add(new JScrollPane(logArea), BorderLayout.SOUTH);

        setVisible(true);
    }

    // Μέθοδος για προσθήκη νέου log
    public void log(String msg) {
        logArea.append(msg + "\n");
    }

    // Ενημέρωση label ταχύτητας internet
    public void setSpeed(double speed) {
        speedLabel.setText("Speed detected: " + speed + " Mbps");
    }

    // Ενημέρωση λίστας διαθέσιμων video
    public void setVideos(String[] videos) {

        // Καθαρισμός προηγούμενων δεδομένων
        videoModel.clear();

        // Προσθήκη όλων των video στη λίστα
        for (String v : videos) {
            videoModel.addElement(v);
        }
    }
}