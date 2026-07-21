package com.bharath.portfolio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bharath.portfolio.model.Contact;
import com.bharath.portfolio.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }
    public Contact getContactById(Long id) {
        return contactRepository.findById(id).orElse(null);
}
    public Contact updateContact(Contact contact) {
        return contactRepository.save(contact);
    }
    public List<Contact> searchContacts(String name) {

        return contactRepository.findByNameContainingIgnoreCase(name);

    }
}