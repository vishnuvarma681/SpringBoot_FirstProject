package com.example.firstproject;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.awt.font.LayoutPath;

@Component
public class dev {

    @Autowired
            @Qualifier("desktop")
    computer comp;

    public void compile(){
        comp.build();
        System.out.println("Created Solid Project");
    }

}
