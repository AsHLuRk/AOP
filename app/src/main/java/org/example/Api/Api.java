package org.example.Api;

import org.example.Services.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Api {
    

@Autowired
 private Userservice userservice;

 @GetMapping("/")

 public String Userlogin(){
   userservice.Userlogin();

    return "User end point login success";
 }


}
