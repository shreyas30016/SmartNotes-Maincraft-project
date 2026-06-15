package com.smartnotes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.smartnotes.data.model.Note

import androidx.room.TypeConverters

@Database(entities = [Note::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class SmartNotesDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
