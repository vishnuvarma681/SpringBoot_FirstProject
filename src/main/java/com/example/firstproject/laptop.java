package com.example.firstproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class laptop implements computer {

    public void build(){
        System.out.println("Project build Successful faster");
    }
}
