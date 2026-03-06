package com.faisalkhan.demowebsite.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class IntroController {
    @GetMapping("/intro")
    public String intro(){
        return "Hi, I am Faisalkhan. Welcome to my world.";
    }
}
