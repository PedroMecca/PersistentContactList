package br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.entity.Contact

@Dao
interface ContactDao {
    @Query ("SELECT * FROM contact")
    fun getContacts() : List <Contact>

    @Query ("SELECT * FROM contact WHERE id = :id")
    fun getContactById (id: Int): Contact?

    @Insert
    fun addContact (contact: Contact)

    @Update
    fun replaceContact(contact: Contact)

    @Delete
    fun removeContact(contact: Contact)
}