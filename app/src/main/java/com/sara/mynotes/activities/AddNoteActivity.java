package com.sara.mynotes.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.sara.mynotes.R;
import com.sara.mynotes.models.Note;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_note);

        Spinner sp = findViewById(R.id.spinnerPriorite);
        sp.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Basse", "Moyenne", "Haute"}
        ));

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            Note note = new Note(
                    ((EditText)findViewById(R.id.etNom)).getText().toString(),
                    ((EditText)findViewById(R.id.etDesc)).getText().toString(),
                    ((EditText)findViewById(R.id.etDate)).getText().toString(),
                    sp.getSelectedItem().toString()
            );

            Intent i = new Intent();
            i.putExtra("note", note);
            setResult(RESULT_OK, i);
            finish();
        });
    }
}
