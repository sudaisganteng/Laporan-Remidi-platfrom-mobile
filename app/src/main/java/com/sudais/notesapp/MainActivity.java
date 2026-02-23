package com.sudais.notesapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sudais.notesapp.data.AppDatabase;
import com.sudais.notesapp.data.Note;
import com.sudais.notesapp.data.NoteWithCategory;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getDatabase(this);

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new NoteAdapter(new NoteAdapter.OnItemClickListener() {

            @Override
            public void onEdit(NoteWithCategory note) {
                Intent i = new Intent(MainActivity.this, com.sudais.notesapp.EditNoteActivity.class);
                i.putExtra("id", note.id);
                startActivity(i);
            }

            @Override
            public void onDelete(NoteWithCategory note) {
                Note n = db.noteDao().getById(note.id);
                db.noteDao().delete(n);
            }
        });

        rv.setAdapter(adapter);

        db.noteDao().getAll().observe(this, notes -> adapter.setNotes(notes));

        findViewById(R.id.fab).setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class)));
    }
}