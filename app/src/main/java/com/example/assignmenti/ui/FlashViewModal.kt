package com.example.assignmenti.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignmenti.Data.UserX
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FlashViewModal: ViewModel() {
    private val _userList = MutableStateFlow<UserX?>(null)
    val userList: StateFlow<UserX?> =
        _userList.asStateFlow()//.asStateFlow() turns the MutableStateFlow into an immutable (read-only) StateFlow.


    fun getUserList()
    {
        viewModelScope.launch {
            val data = RetroFitInsatnce.holdobject.fetchData()
            _userList.value = data.user

        }
    }


    init {
        getUserList()

    }

}