package com.notenest.service;

import com.notenest.model.Note;
import com.notenest.storage.FileStorage;

import java.time.LocalDateTime;
import java.util.List;

/**
 * NoteService.java
 *
 * This is the business logic layer for notes.
 * The UI never talks to FileStorage directly — it always goes through this class.
 *
 * Responsibilities:
 * - Keep an in-memory list of notes while the app is running
 * - Provide add/edit/delete operations
 * - Automatically persist changes to disk using FileStorage
 */
public class NoteService {

    private final FileStorage fileStorage;
    private List<Note> notes;

    public NoteService() {
        this.fileStorage = new FileStorage();
        this.notes = fileStorage.loadNotes();
    }

    /**
     * Returns all notes currently in memory.
     */
    public List<Note> getAllNotes() {
        return notes;
    }

    /**
     * Creates a new note and saves it to disk.
     */
    public Note addNote(String title, String description, String category) {
        Note note = new Note(title, description, category);
        notes.add(note);
        saveToDisk();
        return note;
    }

    /**
     * Updates an existing note's title, description and category.
     * Also refreshes the updatedDate to now.
     * Returns true if the note was found and updated, false otherwise.
     */
    public boolean editNote(String id, String newTitle, String newDescription, String newCategory) {
        Note note = findNoteById(id);

        if (note == null) {
            return false;
        }

        note.setTitle(newTitle);
        note.setDescription(newDescription);
        note.setCategory(newCategory);
        note.setUpdatedDate(LocalDateTime.now());

        saveToDisk();
        return true;
    }

    /**
     * Deletes a note by its id.
     * Returns true if a note was actually removed.
     */
    public boolean deleteNote(String id) {
        boolean removed = notes.removeIf(note -> note.getId().equals(id));

        if (removed) {
            saveToDisk();
        }

        return removed;
    }

    /**
     * Finds a note by its id. Returns null if not found.
     */
    public Note findNoteById(String id) {
        for (Note note : notes) {
            if (note.getId().equals(id)) {
                return note;
            }
        }
        return null;
    }

    /**
     * Toggles the pinned status of a note.
     */
    public void togglePin(String id) {
        Note note = findNoteById(id);
        if (note != null) {
            note.setPinned(!note.isPinned());
            saveToDisk();
        }
    }

    /**
     * Toggles the favorite status of a note.
     */
    public void toggleFavorite(String id) {
        Note note = findNoteById(id);
        if (note != null) {
            note.setFavorite(!note.isFavorite());
            saveToDisk();
        }
    }

    /**
     * Helper method to persist the current in-memory list to disk.
     * Called automatically after every change so nothing is ever lost.
     */
    private void saveToDisk() {
        fileStorage.saveNotes(notes);
    }
}
