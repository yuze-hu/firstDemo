package org.example.firstdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class userController {

    @GetMapping("/user/hello")
    public String getHello() {
        System.out.println("Hello World!!!");
        return null;
    }

}
