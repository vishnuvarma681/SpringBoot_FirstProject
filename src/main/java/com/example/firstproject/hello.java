package com.example.firstproject;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {

    @RequestMapping("/")
    public String greet(){
        return "Hello Vishnu, Welcome to the Spring Tutorial";
    }
}
