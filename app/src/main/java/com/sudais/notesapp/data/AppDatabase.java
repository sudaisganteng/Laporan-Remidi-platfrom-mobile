package com.sudais.notesapp.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Note.class, Category.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract NoteDao noteDao();
    public abstract CategoryDao categoryDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context,
                    AppDatabase.class,
                    "notes_db"
            )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();

            // default categories
            if (INSTANCE.categoryDao().getAll().isEmpty()) {
                INSTANCE.categoryDao().insert(new Category("Pribadi"));
                INSTANCE.categoryDao().insert(new Category("Kuliah"));
                INSTANCE.categoryDao().insert(new Category("Kerja"));
                INSTANCE.categoryDao().insert(new Category("Penting"));
            }
        }
        return INSTANCE;
    }
}