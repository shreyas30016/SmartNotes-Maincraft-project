package com.smartnotes.data.local

import androidx.room.TypeConverter
import com.smartnotes.data.model.NoteCategory

class Converters {
    @TypeConverter
    fun fromCategory(category: NoteCategory): String {
        return category.name
    }

    @TypeConverter
    fun toCategory(category: String): NoteCategory {
        return try {
            NoteCategory.valueOf(category)
        } catch (e: Exception) {
            NoteCategory.OTHER
        }
    }
}
