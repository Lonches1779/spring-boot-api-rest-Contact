package com.example.contacts.service;

import java.util.List;
import java.util.Optional;

import com.example.contacts.model.Contact;
import com.example.contacts.repository.ContacRepository;

public class ContactServiceImpl implements ContactService {

	private final ContacRepository repo;
	
	public ContactServiceImpl(ContacRepository repo){
		this.repo=repo;
	}
	
	@Override
	public List<Contact> findAll() {
		
		return repo.findAll();
	}

	@Override
	public Optional<Contact> findById(long id) {
		
		return repo.findById(id);
	}

	@Override
	public Contact save(Contact contact) {
		
		return repo.save(contact);
	}

	@Override
	public Contact update(Long id, Contact contact) {
		  return repo.findById(id).map(existing -> {
	            existing.setFirstname(contact.getFirstname());
	            existing.setLastname(contact.getLastname());
	            existing.setEmail(contact.getEmail());
	            existing.setPhone(contact.getPhone());
	            return repo.save(existing);
	        }).orElseThrow(() -> new RuntimeException("Contacto no encontrado: " + id));
	    }

	@Override
	public void delete(Long id) {
		repo.deleteById(id);
	}

}
