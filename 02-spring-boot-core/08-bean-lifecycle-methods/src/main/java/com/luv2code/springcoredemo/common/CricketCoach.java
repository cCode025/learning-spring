package com.luv2code.springcoredemo.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {
    public CricketCoach() {
        System.out.println("In constructor "+ getClass().getSimpleName());
    }
    @Override
    public String getDailyWorkout() {
        return "chaitanya Practice fast bowling for 15 minutes";
    }

    // define our init method
    @PostConstruct
    public void init() {
        System.out.println("In Post construct "+ getClass().getSimpleName());
    }

    // define destroy
    @PreDestroy
    public void preDestroy(){
        System.out.println("In preDestroy cleanup "+ getClass().getSimpleName());
    }
}
