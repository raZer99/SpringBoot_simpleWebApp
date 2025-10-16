package com.razer.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return("Welcome to raZer Simple Web App");
    }

    @RequestMapping("/about")
    public String about(){
        return("Hello, I'm Sameer who is learning spring web!!!");
    }
}
