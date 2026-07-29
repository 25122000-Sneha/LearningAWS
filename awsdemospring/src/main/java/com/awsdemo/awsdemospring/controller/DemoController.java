package com.awsdemo.awsdemospring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/hello")
    public String printHello(){
        return "Hello, Welcome to the first AWS deployment!";
    }
    
}
