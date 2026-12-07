package com.example.mvvm_architectur_roomdb

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MyViewModel(private val repository: Repository): ViewModel() {

    val allContacts: LiveData<List<Contacts>> = repository.allContacts

    /**
     * viewModelScope è uno scope legato al ciclo di vita del ViewModel.
     *
     */
    fun insert(contact: Contacts) = viewModelScope.launch {
        repository.insert(contact)
    }

    fun update(contact: Contacts) = viewModelScope.launch {
        repository.update(contact)
    }

    fun delete(contact: Contacts) = viewModelScope.launch {
        repository.delete(contact)
    }

    fun deleteAllContacts() = viewModelScope.launch {
        repository.deleteAllContacts()
    }

    fun getAllContacts(): LiveData<List<Contacts>> {
        return allContacts
    }


}





}