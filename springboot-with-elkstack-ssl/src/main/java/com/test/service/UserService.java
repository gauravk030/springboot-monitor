package com.test.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.User;
import com.test.repository.UserRepository;

@Service
public class UserService{
	
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);
	
	@Autowired
	private UserRepository userRepo;
		
	public List<User> getAll(){
		logger.info("Performing an action...");
		return userRepo.findAll();
	}
	
	public User saveUser(User user) {
		 logger.info("Performing an action...");
		 try {
			 logger.debug("Action completed successfully.");
			 return userRepo.save(user);
	      } catch (Exception e) {
	    	  logger.error("Error while performing the action", e);
	      }
		 
		 return null;
	}
}