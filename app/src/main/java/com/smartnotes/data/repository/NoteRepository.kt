package com.smartnotes.data.repository

import com.smartnotes.data.local.NoteDao
import com.smartnotes.data.model.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val noteDao: NoteDao
) {

    fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()

    fun searchNotes(query: String): Flow<List<Note>> = noteDao.searchNotes(query)
    
    suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)

    fun getNotesCount(): Flow<Int> = noteDao.getNotesCount()

    fun getRecentNotes(): Flow<List<Note>> = noteDao.getRecentNotes()

    fun getFavoriteNotes(): Flow<List<Note>> = noteDao.getFavoriteNotes()

    fun getNotesByCategory(category: String): Flow<List<Note>> = noteDao.getNotesByCategory(category)

    suspend fun insertNote(note: Note) = noteDao.insertNote(note)

    suspend fun updateNote(note: Note) = noteDao.updateNote(note)

    suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)
}
