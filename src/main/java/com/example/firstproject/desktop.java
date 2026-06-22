package com.example.firstproject;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class desktop implements computer {

    public void build(){
        System.out.println("Project build Successful");
    }
}
