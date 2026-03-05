package com.example.demo.controllers;

import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class loginController {
    @Autowired
    UserService userService;

    @GetMapping("/mylogin")
    public String loginPage(){
        return "index";
    }
    @GetMapping("/home")
    public String homePage(){
        return "homepage";
    }
    @PostMapping("/mylogin")
    public String login(@RequestParam String username,
                        @RequestParam String password){

        if(userService.login(username,password)){
            return "redirect:/home";
        }

        return "redirect:/mylogin?error";
    }
}
