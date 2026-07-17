package com.notenest.ui;

import com.notenest.service.NoteService;
import com.notenest.utils.Constants;

import javax.swing.*;
import java.awt.*;

/**
 * MainWindow.java
 *
 * The main application window (Phase 1 - basic skeleton).
 * Currently shows just an empty frame with a title.
 * Toolbar, note cards, and status bar will be added in the next steps.
 */
public class MainWindow extends JFrame {

    private final NoteService noteService;

    public MainWindow() {
        this.noteService = new NoteService();

        initWindow();
    }

    /**
     * Sets up the basic window properties.
     */
    private void initWindow() {
        setTitle(Constants.APP_NAME);
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // opens window in center of screen

        // temporary placeholder content, will be replaced with real UI soon
        JLabel placeholder = new JLabel(Constants.APP_NAME + " - Coming Soon", SwingConstants.CENTER);
        placeholder.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        add(placeholder, BorderLayout.CENTER);
    }
}