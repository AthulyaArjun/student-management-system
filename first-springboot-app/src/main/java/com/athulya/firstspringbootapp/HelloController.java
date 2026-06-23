package com.athulya.firstspringbootapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController tells spring -->This class handles HTTP requests
@RestController
public class HelloController {

    private UserService userService;

    public HelloController(UserService userService){
        this.userService = userService;
    }
    //When client calls: GET /hello execute this method
    @GetMapping("/hello")
    public String hello(){
        return userService.getUserMessage();
        //Spring automatically converts it into an HTTP response.
    }

    //The {} mean a dynamic value will come here
    @GetMapping("/users/{id}")
    //@PathVariable -->Take value from URL and put it into variable id.
    public String getUser(@PathVariable int id){
        return "User id is: "+id;
    }

    @GetMapping("/users")
    public String getUsersByCity(@RequestParam String city){
        return "Users from city: "+city;
    }
}
