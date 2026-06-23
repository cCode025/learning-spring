package com.luv2code.springcoredemo.rest;

import com.luv2code.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // define a private field for the dependency
    private Coach myCoach;
    private Coach myCoachWithQualifier;

    @Autowired
    public DemoController(Coach myCoach, @Qualifier("testCoach") Coach myCoachWithQualifier) {
        this.myCoach = myCoach;
        this.myCoachWithQualifier = myCoachWithQualifier;
    }


    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return
                "This is called with primary annotation '" +
                        myCoach.getDailyWorkout() +
                        "' This is called with qualifier annotation specifing an specific class '" +
                        myCoachWithQualifier.getDailyWorkout();
    }
}






