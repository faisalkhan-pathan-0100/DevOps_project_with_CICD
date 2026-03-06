package com.faisalkhan.demowebsite.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Home {

    @GetMapping("/Home")
    public String home(){
        return "welcom to my website";
    }


}
