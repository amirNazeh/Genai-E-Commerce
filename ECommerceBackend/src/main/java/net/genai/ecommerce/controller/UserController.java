package net.genai.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.model.User;
import net.genai.ecommerce.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/ecommerce")
public class UserController {
    @Autowired
    public UserService userService;

    @PostMapping("/createUser")
    public ResponseEntity<?> createUser() {
        User user = userService.createUser();
        return ResponseEntity.ok(user);
    }

}
