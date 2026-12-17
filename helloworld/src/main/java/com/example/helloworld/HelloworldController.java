package com.example.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloworldController {

    @GetMapping("/")
    public String helloWorld() {
        return "Hello SIDDIK!!! Welcome to the GitFlow demo.";
    }
}
