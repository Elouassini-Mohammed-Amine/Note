package com.yourname.notes.persistence;

import com.yourname.notes.models.Note;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class NoteDaoMemory implements NoteDao {

    private final List<Note> notes = new ArrayList<>();
    private int nextId = 1;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public NoteDaoMemory() {
        String now = getCurrentTimestamp();
        save(new Note(0, "Courses", "Acheter du pain, du lait et des œufs", now, now));
        save(new Note(0, "Travail", "Terminer l'implémentation du DAO en mémoire", now, now));
        save(new Note(0, "Sport", "Séance de course à pied de 30 minutes", now, now));
        save(new Note(0, "Lecture", "Lire 20 pages avant de dormir", now, now));
        save(new Note(0, "Idée projet", "Créer une application de gestion de notes en Java", now, now));
    }

    @Override
    public Note save(Note note) {
        if (note == null) {
            throw new IllegalArgumentException("La note ne peut pas être nulle.");
        }
        String now = getCurrentTimestamp();
        note.setId(nextId++);
        if (note.getCreated_at() == null) {
            note.setCreated_at(now);
        }
        note.setUpdated_at(now);
        notes.add(note);
        return note;
    }

    @Override
    public List<Note> getAll() {
        return new ArrayList<>(notes);
    }

    @Override
    public Note get(int id) {
        for (Note note : notes) {
            if (note.getId() == id) {
                return note;
            }
        }
        return null;
    }

    @Override
    public Note update(Note note) {
        if (note == null) {
            throw new IllegalArgumentException("La note à mettre à jour ne peut pas être nulle.");
        }
        for (int i = 0; i < notes.size(); i++) {
            Note existingNote = notes.get(i);
            if (existingNote.getId() == note.getId()) {
                // Conserve la date de création d'origine si elle n'est pas fournie
                if (note.getCreated_at() == null) {
                    note.setCreated_at(existingNote.getCreated_at());
                }
                note.setUpdated_at(getCurrentTimestamp());
                notes.set(i, note);
                return note;
            }
        }
        throw new NoSuchElementException("Impossible de mettre à jour : aucune note trouvée avec l'ID " + note.getId());
    }

    @Override
    public Note delete(int id) {
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getId() == id) {
                return notes.remove(i);
            }
        }
        throw new NoSuchElementException("Impossible de supprimer : aucune note trouvée avec l'ID " + id);
    }

    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(FORMATTER);
    }
}