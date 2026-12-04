package com.example.mvvm_architectur_roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ContactDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(contact: Contacts)

    @Update(onConflict = OnConflictStrategy.IGNORE)
    fun update(contacts: Contacts)

    fun delete(contact: Contacts)

    @Query("DELETE FROM contacts_table")
    fun deleteAllContacts()

    @Query("SELECT * FROM contacts_table ORDER BY contact_name ASC")
    fun getAllContacts(): LiveData<List<Contacts>>

}
