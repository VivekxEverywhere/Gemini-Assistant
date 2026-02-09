package com.example.geminiassistant.controller;

import com.example.geminiassistant.model.UserModel;
import com.example.geminiassistant.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service){this.service = service;}

    //Create
    @PostMapping("/add-prompt")
    public UserModel addPrompt(@RequestBody UserModel prompt){
        return service.addPrompt(prompt);
    }

    //Display
    @GetMapping("/prompt/{id}")
    public UserModel getPrompt(@PathVariable String id){
        return service.getPrompt(id);
    }
}
