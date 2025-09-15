package com.ustg.authenticationServer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ustg.authenticationServer.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	//User findByuserNameAndPassword(String userName, String password);
	//User findByEmailIdAndPassword(String emailId, String password);
	
	// Custom finder method
	User findByEmailId(String emailId);
	
	boolean existsByEmailId(String emailId);

}
