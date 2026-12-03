package com.yourname.notes.presentation.actions;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.yourname.notes.R;
import com.yourname.notes.models.Note;
import com.yourname.notes.presentation.MainActivity;

public class NoteAction {
    private MainActivity mainActivity;
    public void addNote(Note note){
        View card = LayoutInflater.from(mainActivity)
                .inflate(R.layout.item_note, mainActivity.getNotesContainer(), false);
        TextView cardTitle = card.findViewById(R.id.textNoteTitle);
        TextView cardBody = card.findViewById(R.id.textNoteBody);
        cardTitle.setText(note.getTitle());
        cardBody.setText(note.getDescription());
        cardBody.setVisibility(note.getDescription().isEmpty() ? View.GONE : View.VISIBLE);
        mainActivity.getNotesContainer().addView(card, 0);
    }
    public NoteAction(MainActivity mainActivity){
        this.mainActivity=mainActivity;
    }
}
