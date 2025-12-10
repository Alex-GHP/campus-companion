package com.example.campuscompanion.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String title;

    @NonNull
    public String body;

    public long createdAt;

    public Note(@NonNull String title, @NonNull String body) {
        this.title = title;
        this.body = body;
        this.createdAt = System.currentTimeMillis();
    }
}

