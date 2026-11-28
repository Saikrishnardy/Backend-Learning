package com.sai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    int age;
    public Computer computer;
    @Autowired
    public Alien(@Qualifier(value = "desktop") Computer computer) {
    this.computer = computer;
}
    public void run(){
        computer.compile();

    }
}
