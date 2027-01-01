
package com.codik.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
//@Scope("singleton")
public class UserService {

    private final NotificationService notificationService;
    private String username;
    private int age;

    // Constructor Injection
    @Autowired
    public UserService(@Qualifier("smsNotificationService") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Value("${name}")
    public void setUsername(String username) {
        this.username = username;
    }

    @Value("${age}")
    public void setAge(int age) {
        this.age = age;
    }

    public void notifyUser() {
        String message = "Welcome " + username + ", your age is " + age;
        notificationService.send(message);
    }

    @PostConstruct
    public void init(){
        System.out.println("UserService Initialized");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("UserService Destroyed");
    }
}