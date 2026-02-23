package com.sudais.notesapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.sudais.notesapp.data.AppDatabase;
import com.sudais.notesapp.data.Category;
import com.sudais.notesapp.data.Note;

import java.util.List;

public class AddNoteActivity extends AppCompatActivity {

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        db = AppDatabase.getDatabase(this);

        EditText title = findViewById(R.id.etTitle);
        EditText content = findViewById(R.id.etContent);
        Spinner spinner = findViewById(R.id.spinnerCategory);

        new Thread(() -> {
            List<Category> categories = db.categoryDao().getAll();

            runOnUiThread(() -> {
                ArrayAdapter<Category> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        categories
                );
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
            });
        }).start();

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            Category c = (Category) spinner.getSelectedItem();

            new Thread(() -> {
                db.noteDao().insert(new Note(
                        title.getText().toString(),
                        content.getText().toString(),
                        c.id
                ));
                finish();
            }).start();
        });
    }
}