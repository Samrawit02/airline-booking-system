package com.samrit.controller;

import com.samrit.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public ApiResponse homeController(){

        ApiResponse message = new ApiResponse();
        message.setMessage("hello everyone i'm location service of airline microservices");
        return message;
    }
}
