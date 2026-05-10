package com.springweb.web_application.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet()
    {
        return "Welcome to Spring!!!";
    }

    @RequestMapping("/about")
    public String about() {
        return "Spring web app...";
    }
}
