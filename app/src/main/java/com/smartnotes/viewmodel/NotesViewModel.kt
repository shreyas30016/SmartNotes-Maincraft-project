package com.smartnotes.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartnotes.data.model.Note
import com.smartnotes.data.model.NoteCategory
import com.smartnotes.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NoteRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val noteId: Int = savedStateHandle.get<Int>("noteId") ?: -1

    private val _currentNote = MutableStateFlow<Note?>(null)
    val currentNote = _currentNote.asStateFlow()

    init {
        if (noteId != -1) {
            viewModelScope.launch {
                _currentNote.value = repository.getNoteById(noteId)
            }
        }
    }

    fun saveNote(title: String, content: String, category: NoteCategory, isPinned: Boolean, isFavorite: Boolean) {
        if (title.isBlank() && content.isBlank()) return
        
        viewModelScope.launch {
            val note = currentNote.value
            if (note != null) {
                repository.updateNote(
                    note.copy(
                        title = title,
                        content = content,
                        category = category,
                        isPinned = isPinned,
                        isFavorite = isFavorite,
                        timestamp = System.currentTimeMillis()
                    )
                )
            } else {
                repository.insertNote(
                    Note(
                        title = title,
                        content = content,
                        category = category,
                        isPinned = isPinned,
                        isFavorite = isFavorite
                    )
                )
            }
        }
    }

    fun deleteCurrentNote() {
        viewModelScope.launch {
            currentNote.value?.let { repository.deleteNote(it) }
        }
    }
}
