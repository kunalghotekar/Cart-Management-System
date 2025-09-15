package com.foodnfun.favrioutes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.foodnfun.favrioutes.model.User;
import com.foodnfun.favrioutes.services.FavouriteService;
import com.foodnfun.favrioutes.exception.*;

@RestController
@CrossOrigin
@RequestMapping("/foodnfun/favrioutes")
public class UserFavrioutesController {

    @Autowired
    FavouriteService service;

    @PostMapping("/addUserToDB")
    public ResponseEntity<?> addUserToDB(@RequestBody User user) {
        try {
            User savedUser = service.addUserToDB(user);
            return new ResponseEntity<>("User Successfully added to DB: " + savedUser, HttpStatus.OK);
        } catch (UserAlreadyExist e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/addToFavourites")
    public ResponseEntity<?> addToFavourites(@RequestBody User user) {
        try {
            User savedUser = service.addToFavourites(user);
            return new ResponseEntity<>("Successfully added to favourites: " + savedUser, HttpStatus.OK);
        } catch (ItemAlreadyExist e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/viewAllFavourites/{emailId}")
    public ResponseEntity<?> viewAllFavourites(@PathVariable("emailId") String emailId) {
        try {
            return new ResponseEntity<>(service.viewFavourites(emailId), HttpStatus.OK);
        } catch (UserNotFound e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/deleteFromFavourites/{emailId}/{itemId}")
    public ResponseEntity<String> deleteFromFavourites(@PathVariable String emailId,
                                                       @PathVariable String itemId) {
        try {
            service.deleteFromFavourite(emailId, itemId);
            return ResponseEntity.ok("Item deleted successfully from favourites.");
        } catch (UserNotFound | ItemNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

}
