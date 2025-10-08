package com.android.note.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.android.note.data.NoteDatabase
import com.android.note.note.Note
import com.android.note.note.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository

    // Search query state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Notes list state
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    // Show favorites only
    private val _showFavoritesOnly = MutableStateFlow(false)
    val showFavoritesOnly: StateFlow<Boolean> = _showFavoritesOnly.asStateFlow()

    init {
        val noteDao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        loadNotes()
    }

    // Load notes based on filter
    private fun loadNotes() {
        viewModelScope.launch {
            if (_showFavoritesOnly.value) {
                repository.favoriteNotes.collect { notesList ->
                    filterNotes(notesList)
                }
            } else {
                repository.allNotes.collect { notesList ->
                    filterNotes(notesList)
                }
            }
        }
    }

    // Filter notes by search query
    private fun filterNotes(notesList: List<Note>) {
        val query = _searchQuery.value
        _notes.value = if (query.isBlank()) {
            notesList
        } else {
            notesList.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true)
            }
        }
    }

    // Update search query
    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        loadNotes()
    }

    // Toggle favorites filter
    fun toggleFavoritesFilter() {
        _showFavoritesOnly.value = !_showFavoritesOnly.value
        loadNotes()
    }

    // Add new note
    fun addNote(title: String, description: String) {
        if (title.isBlank()) return

        viewModelScope.launch {
            repository.insertNote(
                Note(
                    title = title.trim(),
                    description = description.trim()
                )
            )
        }
    }

    // Update existing note
    fun updateNote(note: Note, title: String, description: String) {
        if (title.isBlank()) return

        viewModelScope.launch {
            repository.updateNote(
                note.copy(
                    title = title.trim(),
                    description = description.trim(),
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    // Delete note
    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    // Toggle favorite status
    fun toggleFavorite(note: Note) {
        viewModelScope.launch {
            repository.toggleFavorite(note)
        }
    }

    // Get note by ID
    suspend fun getNoteById(noteId: Int): Note? {
        return repository.getNoteById(noteId)
    }
}