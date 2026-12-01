package br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.repository

import android.content.Context
import androidx.room.Room
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.dao.ContactDao
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.database.ContactDatabase
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.entity.Contact

object ContactRepository {
    private lateinit var applicationContext : Context
    fun init(applicationContext: Context){
        this.applicationContext = applicationContext
    }
    private val contactDao:  ContactDao by lazy {
        Room.databaseBuilder(
            applicationContext,
            ContactDatabase::class.java,
            "contact_database"
        ).build().contactDao()
    }

    fun getContacts () = contactDao.getContacts()
    fun getContactById (id: Int) = contactDao.getContactById(id)
    fun addContact(contact: Contact) = contactDao.addContact(contact)
    fun replaceContact (contact: Contact) = contactDao.replaceContact(contact)
    fun removeContact (contact: Contact) = contactDao.removeContact(contact)

}