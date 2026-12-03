package com.yourname.notes.metier;

import com.yourname.notes.models.Note;

import java.util.List;

public interface Service {
    public Note addNote(Note note);
    public List<Note> getAllNotes();
    public Note deleteNote(int id);

    public Note updateNote(Note note);

    public Note getNoteById(int id);
    public void reset();
}
