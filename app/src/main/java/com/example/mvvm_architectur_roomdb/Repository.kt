package com.example.mvvm_architectur_roomdb

import android.app.Application
import androidx.lifecycle.LiveData


class Repository(private val contactDao: ContactDAO): Application() {

    val allContacts: LiveData<List<Contacts>> = contactDao.getAllContacts()

    suspend fun insert(contact: Contacts){
        contactDao.insert(contact)
    }

    suspend fun update(contact: Contacts){
        contactDao.update(contact)
    }

    suspend fun delete(contact: Contacts){
        contactDao.delete(contact)
    }

    suspend fun deleteAllContacts(){
        contactDao.deleteAllContacts()
    }

}