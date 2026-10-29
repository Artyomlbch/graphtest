package com.example.graphdemo.cycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("cycle")
public class CycleB {

    @Autowired
    private CycleA cycleA;
}
