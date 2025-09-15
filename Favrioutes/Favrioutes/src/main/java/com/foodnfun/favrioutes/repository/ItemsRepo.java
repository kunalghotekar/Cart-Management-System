package com.foodnfun.favrioutes.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.foodnfun.favrioutes.model.User;

public interface ItemsRepo extends MongoRepository<User, String> {
}
