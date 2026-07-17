package com.notenest;

import com.notenest.ui.MainWindow;

import javax.swing.SwingUtilities;

/**
 * Main.java
 *
 * Entry point of the NoteNest application.
 * Its only job is to start the Swing UI safely on the Event Dispatch Thread (EDT).
 * No business logic or UI logic lives here.
 */
public class Main {

    public static void main(String[] args) {
        // Swing UI must always run on the Event Dispatch Thread, not the main thread
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}