package org.example.Services;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Service
public class Userservice {


    @Getter
    @Setter
    @AllArgsConstructor
    class User{

        private String name;

        private int age;

        private String password;
    }
    
    User user;

    public Userservice(){
        user = new User("Aayush", 21, "india@123");
    }

    public void Userlogin(){
        System.out.println("User is logged in");
    }
    public void UserloggedOut(){
         System.out.println("User is logged out");
    }
}
