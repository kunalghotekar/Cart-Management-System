package com.foodnfun.favrioutes.services;

import java.util.List;
import com.foodnfun.favrioutes.model.Items;
import com.foodnfun.favrioutes.model.User;
import com.foodnfun.favrioutes.exception.*;

public interface FavouriteService {
    User addToFavourites(User user) throws ItemAlreadyExist;
    List<Items> viewFavourites(String emailId) throws UserNotFound;
    boolean deleteFromFavourite(String emailId, String itemId) throws ItemNotFoundException, UserNotFound;
    User findUser(String emailId);
    User addUserToDB(User user) throws UserAlreadyExist;
    List<User> getAllUsers();
}
