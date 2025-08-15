package com.example.demo.RestApis;

import com.example.demo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Api {

    @Autowired
    UserService userService;

    @GetMapping("/")
    public void userLogin(){
        userService.login();
    }
}
