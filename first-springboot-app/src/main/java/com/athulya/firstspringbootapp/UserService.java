package com.athulya.firstspringbootapp;


import org.springframework.stereotype.Service;

//@Service--> This is a service component, Create Object, Manage Object, Store in Spring Container
@Service
public class UserService {
    public String getUserMessage(){
        return "Message coming from Service Layer";
    }
}
