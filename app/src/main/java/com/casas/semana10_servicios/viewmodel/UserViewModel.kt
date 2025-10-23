package com.casas.semana10_servicios.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.casas.semana10_servicios.data.model.User
import com.casas.semana10_servicios.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UsersUiState {
    data object Loading : UsersUiState()
    data class Success(val users: List<User>) : UsersUiState()
    data class Error(val message: String) : UsersUiState()
}

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _uiState = MutableStateFlow<UsersUiState>(UsersUiState.Loading)
    val uiState: StateFlow<UsersUiState> = _uiState

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    fun loadUsers() {
        _uiState.value = UsersUiState.Loading
        viewModelScope.launch {
            try {
                val users = repository.getUsers()
                _uiState.value = UsersUiState.Success(users)
            } catch (e: Exception) {
                _uiState.value = UsersUiState.Error(e.message ?: "Error al cargar usuarios")
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun filteredUsers(all: List<User>, query: String): List<User> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return all
        return all.filter { user ->
            user.name.lowercase().contains(q) ||
            user.email.lowercase().contains(q) ||
            user.phone.lowercase().contains(q) ||
            user.username.lowercase().contains(q) ||
            user.website.lowercase().contains(q)
        }
    }
}