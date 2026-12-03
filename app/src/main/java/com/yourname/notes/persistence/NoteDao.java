package com.yourname.notes.persistence;

import com.yourname.notes.models.Note;

import java.util.List;

public interface NoteDao {
    public Note save(Note note);
    public List<Note> getAll();
    public Note delete(int id);

    public Note update(Note note);

    public Note get(int id);
}
