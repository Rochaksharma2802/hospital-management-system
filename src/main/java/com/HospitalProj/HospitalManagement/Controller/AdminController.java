package com.HospitalProj.HospitalManagement.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class AdminController {

    @GetMapping("/hello")
    public String Hello()
    {
        return "Hey, I am doctor";
    }

}
