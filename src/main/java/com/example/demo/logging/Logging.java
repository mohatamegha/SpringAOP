package com.example.demo.logging;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
//@Component Annotation is basically needed to tell spring that this Class's beans are to be managed by Spring (creating, wiring, managing) its lifecycle
//While component scanning it creates a singleton bean of this class and puts it in the application context

public class Logging {

    //This means that before you call the login method of UserService, you should call this method
    @Before("execution(public void com.example.demo.services.UserService.login())")
    public void loggingAdvice1(){
        System.out.println("Before advice for login is executed");
    }

    @After("execution(public void com.example.demo.services.UserService.login())")
    public void loggingAdvice2(){
        System.out.println("After advice for login is executed");
    }

    @Around("execution(public void com.example.demo.services.UserService.login())")
    public void loggingAdvice3(){
        System.out.println("Before and after login is executed (using around here)");
    }

    @AfterThrowing("execution(public void com.example.demo.services.UserService.logout())")
    public void loggingAdvice4(){
        System.out.println("Before and after logout is executed (using around here)");
    }

    @AfterReturning("execution(public void com.example.demo.services.UserService.logout())")
    public void loggingAdvice5(){
        System.out.println("AfterReturning advice for logout is run");
    }

    @Pointcut("execution(public * com.example.demo.services.UserService.*(..))")
    public void pointCut(){

    }

    @Before("pointCut()")
    public void loggingAdvice6(){
        System.out.println("Before advice pointcut is executed!");
    }
}
