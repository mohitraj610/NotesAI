package com.github.notesai.dao

import androidx.room.Database
import androidx.room.RoomDatabase
import com.github.notesai.data.Note
import com.github.notesai.interfaces.NoteDao

@Database(entities = [Note::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}