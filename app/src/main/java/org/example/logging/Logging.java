package org.example.logging;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {
    

 @Before("execution(public void java.Services.Userservice.Userlogin())")
 

 public void LoggingAdvice1(){
 System.out.println("Before loggin in this is the advice");
 }

 @After("excution(public void java.Services.Userservice.Userlogin()")

 public void LoggingAdvice2(){
    System.out.println("This is the advice after the logging in");
 }

}
