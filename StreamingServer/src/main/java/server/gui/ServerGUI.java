package server.gui;

import javax.swing.*;
import java.awt.*;

public class ServerGUI extends JFrame {

    public JTextArea logArea = new JTextArea();

    // Περιοχή που εμφανίζει τη διαθέσιμη video library
    public JTextArea libraryArea = new JTextArea();

    // Label κατάστασης server
    public JLabel statusLabel =
            new JLabel("Server: STOPPED");

    // Constructor 
    public ServerGUI() {

        setTitle("Streaming Server");

        setSize(800, 500);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());
        
        libraryArea.setEditable(false);

        logArea.setEditable(false);

        JSplitPane split = new JSplitPane(

                JSplitPane.HORIZONTAL_SPLIT,

                new JScrollPane(libraryArea),

                new JScrollPane(logArea)
                
        );
        
        split.setDividerLocation(500);

        add(statusLabel, BorderLayout.NORTH);

        add(split, BorderLayout.CENTER);

        setVisible(true);
    }

    // Προσθήκη νέου log
    public void log(String msg) {

        logArea.append(msg + "\n");
    }

    // Αλλαγή status server
    public void setStatus(String msg) {

        statusLabel.setText(msg);
    }

    // Εμφάνιση video library στο GUI
    public void setLibrary(String text) {

        libraryArea.setText(text);
    }
}