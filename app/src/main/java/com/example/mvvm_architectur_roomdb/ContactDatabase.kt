package com.example.mvvm_architectur_roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Contacts::class], version = 1, exportSchema = false)
abstract class ContactDatabase: RoomDatabase()  {

    abstract fun getContactDao(): ContactDAO

    //singleton Pattern
    private var dbIstance: ContactDatabase? = null

    fun getDatabase(context: Context): ContactDatabase {
        if (dbIstance == null) {
            synchronized(this) {
                dbIstance = Room.databaseBuilder(
                    context.applicationContext,
                    ContactDatabase::class.java,
                    "contact_database"
                ).build()
            }
        }
        return dbIstance!!
    }




}