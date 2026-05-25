package com.example.cocoland.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.cocoland.entity.User;
import com.example.cocoland.reop.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class Authcontroller {

    @Autowired
    private UserRepository repo;

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if(repo.findByUsername(user.getUsername()) != null){
            return "User already exists";
        }

        repo.save(user);
        return "Register success";
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user){

        User u = repo.findByUsername(user.getUsername());

        if(u != null && u.getPassword().equals(user.getPassword())){
            return "Login success";
        }

        return "Invalid login";
    }
}