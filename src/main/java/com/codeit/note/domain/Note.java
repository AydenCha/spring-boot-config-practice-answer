package com.codeit.note.domain;

import java.util.UUID;

public class Note {

    private final UUID id;
    private final long createdAt;
    private String title;
    private String content;

    public Note(String title, String content, long createdAt) {
        this.id = UUID.randomUUID();
        this.createdAt = createdAt;
        this.title = title;
        this.content = content;
    }

    public UUID getId() {
        return id;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "Note{title='" + title + "', content='" + content + "'}";
    }
}
