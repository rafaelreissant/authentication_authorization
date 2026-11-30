package com.example.identification.controller;

import com.example.identification.secure.CustomAuthentication;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class LoginViewController {

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/")
    @ResponseBody
    public String homePage(Authentication authentication){
        if (authentication instanceof CustomAuthentication customAuthentication){
            System.out.println(customAuthentication.getUserModel());
        }

        return "Olá" + authentication.getName();
    }
}
