package com.example.cocoland.controller;

import com.example.cocoland.entity.Contact;
import com.example.cocoland.reop.Contactrepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*")
public class ContactController {

    private final Contactrepo repo;

    public ContactController(Contactrepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public String save(@RequestBody Contact contact) {
        repo.save(contact);
        return "success";
    }

    @GetMapping
    public List<Contact> getAll() {
        return repo.findAll();
    }
}