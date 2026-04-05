package com.cfs.SecurityProjectP04.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/hello")
    public String hello()
    {
        return  "Hello Buddy...!!!";

    }
    @GetMapping("/info")
    public String info()
    {
        return "I  am rushi LAst login at 4pm";
    }
    @GetMapping("/test")
    public String test()
    {
        return "testing app";
    }
}
