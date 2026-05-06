package com.java.sb2.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SB2Controller {

    @RequestMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }


}
