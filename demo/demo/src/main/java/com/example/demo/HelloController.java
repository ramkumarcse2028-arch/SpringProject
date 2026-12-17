package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("hello")
    public String hello(){
        return "<h1>Hello Word</h1>";
    }
    @GetMapping("bye")
    public String greetBy(){
        return "<h1>Bye</h1>";
    }

}

