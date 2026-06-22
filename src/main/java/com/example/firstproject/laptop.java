package com.example.firstproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class laptop {

    private final dev d;
    public laptop(dev d){
        this.d = d;
    }

    public void build(){
        d.compile();
        System.out.println("Project build Successful");
    }
}
