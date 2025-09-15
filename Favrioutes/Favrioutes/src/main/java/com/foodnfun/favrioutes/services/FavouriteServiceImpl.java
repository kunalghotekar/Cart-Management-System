package com.foodnfun.favrioutes.services;

import com.foodnfun.favrioutes.exception.*;
import com.foodnfun.favrioutes.model.Items;
import com.foodnfun.favrioutes.model.User;
import com.foodnfun.favrioutes.repository.ItemsRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FavouriteServiceImpl implements FavouriteService {

    @Autowired
    private ItemsRepo repo;

    // Add new user to MongoDB
    @Override
    public User addUserToDB(User user) throws UserAlreadyExist {
        if (repo.existsById(user.getEmailId())) {
            throw new UserAlreadyExist("User already exists with email: " + user.getEmailId());
        }
        // ensure items list is not null
        if (user.getItems() == null) {
            user.setItems(new ArrayList<>());
        }
        return repo.save(user);
    }

    // Add item to user's favourites
    @Override
    public User addToFavourites(User user) throws ItemAlreadyExist, UserNotFound {
        User existingUser = repo.findById(user.getEmailId())
                .orElseThrow(() -> new UserNotFound("User not found with email: " + user.getEmailId()));

        List<Items> favItems = existingUser.getItems();
        if (favItems == null) {
            favItems = new ArrayList<>();
        }

        // add only unique items
        for (Items newItem : user.getItems()) {
            boolean exists = favItems.stream()
                    .anyMatch(item -> item.getId().equals(newItem.getId()));
            if (exists) {
                throw new ItemAlreadyExist("Item already exists in favourites: " + newItem.getTitle());
            }
            favItems.add(newItem);
        }

        existingUser.setItems(favItems);
        return repo.save(existingUser);
    }

    // View all favourites for a user
    @Override
    public List<Items> viewFavourites(String emailId) throws UserNotFound {
        User user = repo.findById(emailId)
                .orElseThrow(() -> new UserNotFound("User not found with email: " + emailId));

        return (user.getItems() != null) ? user.getItems() : new ArrayList<>();
    }

    // Delete item from favourites
    @Override
    public boolean deleteFromFavourite(String emailId, String itemId) throws ItemNotFoundException, UserNotFound {
        User user = repo.findById(emailId)
                .orElseThrow(() -> new UserNotFound("User not found with email: " + emailId));

        List<Items> favItems = user.getItems();
        if (favItems == null || favItems.isEmpty()) {
            throw new ItemNotFoundException("No favourites found for user: " + emailId);
        }

        boolean removed = favItems.removeIf(item -> item.getId().equals(itemId));

        if (!removed) {
            throw new ItemNotFoundException("Item not found with id: " + itemId);
        }

        repo.save(user);
        return true;
    }

    // Find user by email
    @Override
    public User findUser(String emailId) {
        return repo.findById(emailId).orElse(null);
    }

    // Get all users
    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}
