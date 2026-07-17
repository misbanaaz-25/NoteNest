package com.notenest.storage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notenest.model.Note;
import com.notenest.utils.Constants;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * FileStorage.java
 *
 * Responsible ONLY for reading and writing notes to disk as JSON.
 * This class knows nothing about business rules (sorting, searching, validation).
 * It just knows how to persist a List<Note> and bring it back.
 */
public class FileStorage {

    // Gson instance configured to handle LocalDateTime and pretty print the JSON
    private final Gson gson;

    public FileStorage() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();
    }

    /**
     * Saves the given list of notes to the notes.json file.
     * Creates the data folder if it doesn't already exist.
     */
    public void saveNotes(List<Note> notes) {
        try {
            createDataFolderIfNotExists();

            try (FileWriter writer = new FileWriter(Constants.NOTES_FILE_PATH)) {
                gson.toJson(notes, writer);
            }
        } catch (IOException e) {
            System.err.println("Failed to save notes: " + e.getMessage());
        }
    }

    /**
     * Loads notes from notes.json file.
     * If the file doesn't exist yet (first run), returns an empty list
     * instead of crashing.
     */
    public List<Note> loadNotes() {
        Path filePath = Paths.get(Constants.NOTES_FILE_PATH);

        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(Constants.NOTES_FILE_PATH)) {
            Type listType = new TypeToken<ArrayList<Note>>() {}.getType();
            List<Note> notes = gson.fromJson(reader, listType);

            // fromJson can return null if the file is empty
            return (notes != null) ? notes : new ArrayList<>();

        } catch (IOException e) {
            System.err.println("Failed to load notes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Makes sure the "data" folder exists before we try to write into it.
     */
    private void createDataFolderIfNotExists() throws IOException {
        Path folderPath = Paths.get(Constants.DATA_FOLDER);
        if (!Files.exists(folderPath)) {
            Files.createDirectories(folderPath);
        }
    }
}