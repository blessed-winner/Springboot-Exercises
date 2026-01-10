package com.xenon.user_registration;

import java.util.HashMap;

import org.springframework.stereotype.Service;

@Service
public class InMemoryUserRepository implements UserRepository {
    HashMap<String,User> users = new HashMap<>();
    @Override
    public void save(User newUser){
        users.put(newUser.getEmail(),newUser);
        for(String i:users.keySet()){
             System.out.println("key: " + i + " Value: " +users.get(i));
        }
    }
}
