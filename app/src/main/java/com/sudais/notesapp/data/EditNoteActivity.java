package com.sudais.notesapp;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.sudais.notesapp.data.*;

import java.util.List;

public class EditNoteActivity extends AppCompatActivity {

    private AppDatabase db;
    private EditText etTitle, etContent;
    private Spinner spinnerCategory;
    private Button btnUpdate, btnDelete;

    private int noteId;
    private Note currentNote;
    private List<Category> categories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        db = AppDatabase.getDatabase(this);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        noteId = getIntent().getIntExtra("id", -1);
        currentNote = db.noteDao().getById(noteId);

        if (currentNote == null) {
            finish();
            return;
        }

        // ✅ gunakan getter
        etTitle.setText(currentNote.getTitle());
        etContent.setText(currentNote.getContent());

        loadCategories();

        btnUpdate.setOnClickListener(v -> updateNote());
        btnDelete.setOnClickListener(v -> deleteNote());
    }

    private void loadCategories() {
        categories = db.categoryDao().getAll();

        ArrayAdapter<Category> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // set category lama
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).id == currentNote.getCategoryId()) {
                spinnerCategory.setSelection(i);
                break;
            }
        }
    }

    private void updateNote() {
        Category selected = (Category) spinnerCategory.getSelectedItem();

        if (selected == null) {
            Toast.makeText(this, "Pilih kategori!", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ gunakan setter
        currentNote.setTitle(etTitle.getText().toString());
        currentNote.setContent(etContent.getText().toString());
        currentNote.setCategoryId(selected.id);

        db.noteDao().update(currentNote);

        Toast.makeText(this, "Catatan diperbarui", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void deleteNote() {
        db.noteDao().delete(currentNote);
        Toast.makeText(this, "Catatan dihapus", Toast.LENGTH_SHORT).show();
        finish();
    }
}