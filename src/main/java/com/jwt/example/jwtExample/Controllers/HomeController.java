package com.jwt.example.jwtExample.Controllers;
import com.jwt.example.jwtExample.Entity.User;
import com.jwt.example.jwtExample.Service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private Userservice userservice;

    @GetMapping("/user")
    public List<User> getUser(){
       System.out.println("getting users");
       return  userservice.getStore();
    }
    @GetMapping("/loggedInuser")
    public String getLoggedinUser(Principal principal){ // it will give us the current user
        return principal.getName();
    }
}
