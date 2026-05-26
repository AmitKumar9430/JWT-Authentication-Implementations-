package com.jwt.example.jwtExample.Service;

import com.jwt.example.jwtExample.Entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class Userservice {

    private List<User> Store=new ArrayList<>();
    public Userservice() {
        Store.add(new User(UUID.randomUUID().toString(),"amit","amit"));
        Store.add(new User(UUID.randomUUID().toString(),"Kumar","Kumar@gmailcom"));
        Store.add(new User(UUID.randomUUID().toString(),"singh","singh@gmailcom"));
        Store.add(new User(UUID.randomUUID().toString(),"Amitkumar","Amitkumar@gmailcom"));
    }
    public List<User> getStore(){
        return  Store;
    }

}
