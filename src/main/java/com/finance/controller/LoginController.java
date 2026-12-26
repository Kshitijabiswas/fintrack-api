package com.finance.controller;


import com.finance.FintrackApplication;
import com.finance.dto.UserDto;
import com.finance.service.LoginService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
@EnableWebSecurity
public class LoginController {
    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);
    LoginService loginService;

    LoginController(LoginService loginService){
        this.loginService = loginService;
    }
    @PostMapping("/user/create")
    public UserDto createUser(@RequestBody UserDto newUser) {
        logger.debug("Creating a new user with user name as {}.",newUser.username());
        loginService.save(newUser);
        // Save the user to the database here
        return newUser;
    }
}