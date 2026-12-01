package br.edu.ifsp.scl.sc303500x.persistentcontactlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.entity.Contact
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.entity.Contact.Companion.INVALID_CONTACT_ID
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.Operation
import br.edu.ifsp.scl.sc303500x.persistentcontactlist.model.repository.ContactRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ContactViewModel(application: Application) : AndroidViewModel(application) {
    private val _currentContact = MutableStateFlow(Contact())
    val currentContact: StateFlow<Contact> = _currentContact.asStateFlow()

    private val _contactList: MutableStateFlow<List<Contact>> = MutableStateFlow(emptyList())
    val contactList: StateFlow<List<Contact>> = _contactList.asStateFlow()

    private val _operation: MutableStateFlow<Operation> = MutableStateFlow(Operation.NEW_OR_EDIT)
    val operation: StateFlow<Operation> = _operation.asStateFlow()

    init {
        ContactRepository.init (application.applicationContext)
        updateContactList ()
    }

    private  fun updateContactList (){
        viewModelScope.launch (Dispatchers.IO) {
            _contactList.value = ContactRepository.getContacts()
        }
    }

    fun saveContact(contact: Contact) {
        viewModelScope.launch(Dispatchers.IO) {
            if (contact.id == INVALID_CONTACT_ID) {
                val nextId = (_contactList.value.maxOfOrNull {it.id } ?: 0) + 1
                val newContact = contact.copy(id = nextId)
                _contactList.update { it + newContact}
                ContactRepository.addContact(newContact)
            } else {
                _contactList.update { list -> list.map { if (it.id == contact.id) contact else it } }
                ContactRepository.replaceContact(contact)
            }
        }
    }

    fun updateCurrentContactAndOperation(contact: Contact, operation: Operation) {
        _currentContact.value = contact
        _operation.value = operation
    }

    fun removeContact(contact: Contact) {
        viewModelScope.launch (Dispatchers.IO){
            _contactList.update { list -> list.filterNot { it.id == contact.id } }
            ContactRepository.removeContact(contact)
        }
    }
}