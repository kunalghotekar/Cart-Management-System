package com.ustg.authenticationServer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ustg.authenticationServer.model.User;
import com.ustg.authenticationServer.service.UserService;

@RestController
@RequestMapping("/api/foodnfun")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/adduser")
    public ResponseEntity<?> addUser(@RequestBody User profile) {
        try {
            User user = service.addUser(profile);
            return new ResponseEntity<User>(user, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.FORBIDDEN);
        }
    }
}
