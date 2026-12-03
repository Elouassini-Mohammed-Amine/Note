package com.yourname.notes.persistence;

import com.yourname.notes.models.Note;

import java.util.Collections;
import java.util.List;

public class NoteDaoRestApi implements NoteDao{
    @Override
    public Note save(Note note) {
        return null;
    }

    @Override
    public List<Note> getAll() {
        return Collections.emptyList();
    }

    @Override
    public Note delete(int id) {
        return null;
    }

    @Override
    public Note update(Note note) {
        return null;
    }

    @Override
    public Note get(int id) {
        return null;
    }
}
