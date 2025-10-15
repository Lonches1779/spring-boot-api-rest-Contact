package com.example.contacts.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.contacts.model.Contact;
import com.example.contacts.service.ContactService;


@RestController
@RequestMapping("/api/contacts")
public class ContactController {
	@Autowired
	private  ContactService service;
	
	public ContactController(ContactService service) {
		this.service = service;
		
	}
	@GetMapping
	public List<Contact> getAll(){
		return service.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Contact> getById(@PathVariable Long id){
		return service.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<Contact> update(@PathVariable Long id,@RequestBody Contact contact){
		try {
			Contact updated =service.update(id, contact);
			return ResponseEntity.ok(updated);
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
		
		
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
	

}
