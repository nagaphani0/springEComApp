package com.example.sixx.controller;

import com.example.sixx.dto.SignUpDTO;
import com.example.sixx.dto.UserDTO;
import com.example.sixx.dto.loginDTO;
import com.example.sixx.services.auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public UserDTO signUp(@RequestBody SignUpDTO dto){

        return authService.createUser(dto);
    }
//    @PostMapping("/login")
//    public loginDTO logIn(@RequestBody loginDTO dto){
//
//        authService.loginService(dto);
//    }
}
