package com.example.demo.services;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class UserService {

    User user;
    public UserService(){
        user = new User("Megha", 21, "Kolkata");
    }

    @GetMapping("/")
    public void login(){
        System.out.println("Logging user in");
    }

    @GetMapping("/my-logout")
    public void logout(){
        System.out.println("Logging user out");
        //throw new Exception("Logout failed!");
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public class User{
        private String name;
        private int age;
        private String address;
    }
}
