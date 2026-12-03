package com.yourname.notes.presentation;

import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.yourname.notes.R;
import com.yourname.notes.metier.DefaultService;
import com.yourname.notes.metier.Service;
import com.yourname.notes.presentation.actions.NoteAction;

public class MainActivity extends AppCompatActivity {
    private Service service;
    private LinearLayout notesContainer;
    private NoteAction noteAction;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        notesContainer =findViewById(R.id.notesContainer);
        service = DefaultService.getInstance();
        noteAction=new NoteAction(this);
        service.getAllNotes().stream().forEach(note -> noteAction.addNote(note));


    }
    public LinearLayout getNotesContainer(){
        return this.notesContainer;
    }

}
