package com.example.contacts.service;

import java.util.List;
import java.util.Optional;
import com.example.contacts.model.Contact;

public interface ContactService {
	List<Contact> findAll();
	Optional<Contact> findById(long id);
	Contact save(Contact contact);
	Contact update(Long id,Contact contact);
	void delete(Long id);
}
