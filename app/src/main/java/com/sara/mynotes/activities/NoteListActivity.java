package com.sara.mynotes.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.sara.mynotes.*;
import com.sara.mynotes.adapters.NoteAdapter;
import com.sara.mynotes.models.Note;
import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {

    ArrayList<Note> notes = new ArrayList<>();
    NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        ListView listView = findViewById(R.id.listViewNotes);
        Button btnAdd = findViewById(R.id.btnAdd);

        adapter = new NoteAdapter(this, notes);
        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v ->
                startActivityForResult(
                        new Intent(this, AddNoteActivity.class), 1)
        );

        listView.setOnItemClickListener((a, v, pos, id) -> {
            Intent i = new Intent(this, DetailsNoteActivity.class);
            i.putExtra("note", notes.get(pos));
            startActivity(i);
        });
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == 1 && res == RESULT_OK) {
            notes.add((Note) data.getSerializableExtra("note"));
            adapter.notifyDataSetChanged();
        }
    }
}
