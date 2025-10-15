package com.example.contacts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.contacts.model.Contact;

public interface ContacRepository extends JpaRepository<Contact, Long> {
  // aquí puedes añadir búsquedas custom si las necesitas (findByEmail, etc.)
}




