package com.example.mvvm_architectur_roomdb

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts_table")
class Contacts {


    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "contact_id")
    var id: Int? = null
    @ColumnInfo(name = "contact_name")
    var nome: String? = null
    @ColumnInfo(name = "contact_email")
    var email: String? = null



}