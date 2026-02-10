package br.com.marinas.basic_auth.controller;

import br.com.marinas.basic_auth.model.User;
import br.com.marinas.basic_auth.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user){
        return this.userService.save(user);
    }

    @GetMapping("/teste-login")
    public String testUser(){
        return "logado";
    }
}
