package com.ustg.authenticationServer.service;

import com.ustg.authenticationServer.model.User;
import com.ustg.authenticationServer.exception.UserAlreadyExist;
import com.ustg.authenticationServer.exception.UserNotFoundException;

public interface UserService {
    User addUser(User profile) throws UserAlreadyExist;
    boolean validateUser(User profile);
    User findUserByEmail(String emailid) throws UserNotFoundException;
    User updateUser(User user, int userId) throws UserNotFoundException;
}
