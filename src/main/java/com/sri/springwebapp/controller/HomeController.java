package com.sri.springwebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greetMessage(){
        return "Hello, welcome to spring boot application..!";
    }
}
