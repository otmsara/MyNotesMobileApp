package com.sara.mynotes.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.sara.mynotes.R;
import com.sara.mynotes.models.Note;

public class DetailsNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_details_note);

        Note note = (Note) getIntent().getSerializableExtra("note");

        ((TextView)findViewById(R.id.txtNom)).setText(note.getNom());
        ((TextView)findViewById(R.id.txtDesc)).setText(note.getDescription());
        ((TextView)findViewById(R.id.txtDate)).setText(note.getDate());
        ((TextView)findViewById(R.id.txtPriorite)).setText(note.getPriorite());
    }
}
