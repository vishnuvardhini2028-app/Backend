package com.example.cocoland.reop;

import com.example.cocoland.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Contactrepo extends JpaRepository<Contact, Long> {}
