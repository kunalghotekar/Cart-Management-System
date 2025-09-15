package com.ustg.authenticationServer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ustg.authenticationServer.exception.UserAlreadyExist;
import com.ustg.authenticationServer.exception.UserNotFoundException;
import com.ustg.authenticationServer.model.User;
import com.ustg.authenticationServer.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo repo;

    @Override
    public User addUser(User profile) throws UserAlreadyExist {
        if (repo.existsByEmailId(profile.getEmailId())) {
            throw new UserAlreadyExist("User already exists with email: " + profile.getEmailId());
        }
        return repo.save(profile);
    }

    @Override
    public boolean validateUser(User profile) {
        User user = repo.findByEmailId(profile.getEmailId());
        return user != null && user.getPassword().equals(profile.getPassword());
    }

    @Override
    public User findUserByEmail(String emailId) throws UserNotFoundException {
        User user = repo.findByEmailId(emailId);
        if (user == null) {
            throw new UserNotFoundException("User not found with email: " + emailId);
        }
        return user;
    }

    @Override
    public User updateUser(User updatedUser, int userId) throws UserNotFoundException {
        User existingUser = repo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));

        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setHeight(updatedUser.getHeight());
        existingUser.setWeight(updatedUser.getWeight());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setEmailId(updatedUser.getEmailId());

        return repo.save(existingUser);
    }
}


