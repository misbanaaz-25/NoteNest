package com.notenest.utils;

/**
 * Constants.java
 *
 * Central place to store all fixed values used across the application.
 * This avoids "magic numbers" and hardcoded strings scattered everywhere,
 * and makes future changes easy — update once, applies everywhere.
 */
public class Constants {

    // private constructor so no one can accidentally create an object of this class
    private Constants() {
    }

    // ---------- Application Info ----------
    public static final String APP_NAME = "NoteNest";
    public static final String APP_VERSION = "1.0.0";

    // ---------- File Storage ----------
    public static final String DATA_FOLDER = "data";
    public static final String NOTES_FILE_NAME = "notes.json";
    public static final String NOTES_FILE_PATH = DATA_FOLDER + "/" + NOTES_FILE_NAME;

    // ---------- Default Note Values ----------
    public static final String DEFAULT_BACKGROUND_COLOR = "#FFFFFF";
    public static final int DEFAULT_FONT_SIZE = 14;
    public static final String DEFAULT_CATEGORY = "Personal";

    // ---------- Categories ----------
    public static final String[] CATEGORIES = {
            "Personal",
            "College",
            "Office",
            "Important",
            "Ideas",
            "Shopping",
            "Travel"
    };

    // ---------- UI Sizing ----------
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 650;
    public static final int NOTE_CARD_WIDTH = 220;
    public static final int NOTE_CARD_HEIGHT = 180;

    // ---------- Theme Colors (Light Mode) ----------
    public static final String LIGHT_BACKGROUND = "#F5F5F5";
    public static final String LIGHT_CARD_COLOR = "#FFFFFF";
    public static final String LIGHT_TEXT_COLOR = "#212121";

    // ---------- Theme Colors (Dark Mode) ----------
    public static final String DARK_BACKGROUND = "#1E1E1E";
    public static final String DARK_CARD_COLOR = "#2C2C2C";
    public static final String DARK_TEXT_COLOR = "#EEEEEE";
}
