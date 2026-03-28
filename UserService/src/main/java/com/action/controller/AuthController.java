package com.action.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.action.entity.User;
import com.action.jwt.JwtService;

@RestController
public class AuthController {

@Autowired
JwtService jwtService;

@PostMapping("/auth")
public String login(@RequestBody User user){

return jwtService.generatedToken(
user.getEmail(),user.getRole(),user.getId()

);

}
}
