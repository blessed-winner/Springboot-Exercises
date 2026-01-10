package com.xenon.user_registration;

import org.springframework.stereotype.Service;

@Service("user")
public class UserService {

    User newUser = new User(2,"vortex@gmail.com","vortex@123","Vortex");

    InMemoryUserRepository userRepository;
    EmailNotificationService emailNotificationService;

    public UserService(InMemoryUserRepository userRepository,EmailNotificationService emailNotificationService){
        this.userRepository = userRepository;
        this.emailNotificationService = emailNotificationService;
    }

    public void register(){
        userRepository.save(newUser);
        emailNotificationService.send("New User Registered: ",newUser.getEmail());    
    }
}
