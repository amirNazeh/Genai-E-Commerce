package net.genai.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.model.User;
import net.genai.ecommerce.service.UserService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/" , "http://dashboard.genai-test.site",
"http://genai-test.site"})
public class UserController {
    @Autowired
    public UserService userService;

    @PostMapping("/createUser")
    public ResponseEntity<?> createUser() {
        User user = userService.createUser();
        return ResponseEntity.ok(user);
    }

}
