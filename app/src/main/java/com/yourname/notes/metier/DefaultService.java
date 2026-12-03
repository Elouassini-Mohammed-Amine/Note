package com.yourname.notes.metier;

import com.yourname.notes.models.Note;
import com.yourname.notes.persistence.NoteDao;
import com.yourname.notes.persistence.NoteDaoMemory;

import java.util.Collections;
import java.util.List;
   public class DefaultService implements Service{
    //Bridge
    private NoteDao noteDao;
    private static DefaultService instance = null;
    public static DefaultService getInstance(){
        if (instance == null)
            instance = new DefaultService();
        return instance;
    }
    private DefaultService(){
        noteDao = new NoteDaoMemory();

    }
    @Override
    public Note addNote(Note note) {
        return noteDao.save(note);
    }

    @Override
    public List<Note> getAllNotes() {
        return noteDao.getAll();

    }

    @Override
    public Note deleteNote(int id) {
        return noteDao.delete(id);
    }

    @Override
    public Note updateNote(Note note) {
        return noteDao.update(note);
    }

    @Override
    public Note getNoteById(int id) {
        return noteDao.get(id);
    }

    @Override
    public void reset() {
        noteDao.getAll().stream().forEach(note -> noteDao.delete(note.getId()));
    }

}
