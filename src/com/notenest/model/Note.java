package com.notenest.model;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

/**
 * Note.java
 *
 * This is the core data model of NoteNest.
 * It represents a single note and holds all the information
 * related to it — nothing more, nothing less.
 *
 * This class does NOT contain any business logic (no save/load/search logic).
 * That logic belongs to the service and storage layers.
 */
public class Note {

    // unique id for every note, generated automatically
    private final String id;

    private String title;
    private String description;
    private String category;

    private final LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    private boolean pinned;
    private boolean favorite;

    // hex color code, e.g. "#FFEB3B"
    private String backgroundColor;

    private int fontSize;

    private Set<String> tags;

    /**
     * Constructor used when creating a brand new note.
     * id and createdDate are auto generated here.
     */
    public Note(String title, String description, String category) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.category = category;

        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();

        // sensible defaults for a new note
        this.pinned = false;
        this.favorite = false;
        this.backgroundColor = "#FFFFFF";
        this.fontSize = 14;
    }

    // ---------- Getters and Setters ----------

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public Set<String> getTags() {
        return tags;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Note{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", pinned=" + pinned +
                ", favorite=" + favorite +
                '}';
    }
}