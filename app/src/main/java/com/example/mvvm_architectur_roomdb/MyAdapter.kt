package com.example.mvvm_architectur_roomdb

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvm_architectur_roomdb.databinding.ContactListItemBinding

class MyAdapter : RecyclerView.Adapter<MyAdapter.ContactViewHolder>() {

    private val contacts = mutableListOf<Contacts>()

    // ViewHolder
    class ContactViewHolder(
        private val binding: ContactListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(contact: Contacts) {
            binding.textName.text = contact.nome ?: ""
            binding.textEmail.text = contact.email ?: ""
        }
    }

    // Crea il ViewHolder
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactViewHolder {

        val binding = ContactListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ContactViewHolder(binding)
    }

    // Collega i dati alle View
    override fun onBindViewHolder(
        holder: ContactViewHolder,
        position: Int
    ) {
        val currentContact = contacts[position]
        holder.bind(currentContact)
    }

    // Numero di elementi
    override fun getItemCount(): Int {
        return contacts.size
    }

    // Aggiorna la lista
    fun setContacts(contactList: List<Contacts>) {
        contacts.clear()
        contacts.addAll(contactList)
        notifyDataSetChanged()
    }
}