package br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.database

import androidx.room.Database
import androidx.room.RoomDatabase
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.dao.ContactDao
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.entity.Contact

@Database (entities = [Contact::class], version = 1)
abstract class ContactDatabase: RoomDatabase () {
    abstract fun contactDao(): ContactDao
}