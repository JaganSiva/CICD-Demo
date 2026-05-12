package com.wipro.cicd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cicd") // Removed the semicolon here
public class WelcomeController {

    @GetMapping
    public String welcome() {
    	
        // Executable code must be inside a method
        System.out.println("welcome to github test repositoryyy");
        return "Welcome to GitHub Test Repository!";
    }
}
