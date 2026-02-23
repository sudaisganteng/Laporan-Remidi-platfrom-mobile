package com.sudais.notesapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(Note note);

    @Update
    void update(Note note);

    @Delete
    void delete(Note note);

    @Query("SELECT notes.id, notes.title, notes.content, categories.name AS categoryName " +
            "FROM notes JOIN categories ON notes.categoryId = categories.id ORDER BY notes.id DESC")
    LiveData<List<NoteWithCategory>> getAll();

    @Query("SELECT * FROM notes WHERE id=:id")
    Note getById(int id);
}