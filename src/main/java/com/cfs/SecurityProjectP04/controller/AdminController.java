package com.cfs.SecurityProjectP04.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/dashboard")
    public  String adminDashBoard()
    {
        return  "Welcome To Admin DashBoard..!!!";
    }

    @GetMapping("/users")
    public String getUser()
    {
        return  "amit,kiran,suraj,anaya,sakshi,tanmay";
    }
}
