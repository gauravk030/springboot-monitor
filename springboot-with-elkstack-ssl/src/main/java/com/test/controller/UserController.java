package com.test.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.test.model.User;
import com.test.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/getAll")
	public ResponseEntity<List<User>> getUsers() {
		logger.info("get all user starting...");
		List<User> users = userService.getAll();
		if(users == null ) {
			logger.info("no users found");
			return new ResponseEntity<List<User>>(users,HttpStatus.NOT_FOUND);
		}
		logger.info("return all users");
		return new ResponseEntity<List<User>>(users,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/saveUser")
	public ResponseEntity<User> saveUser(@RequestBody User user) {
		logger.info("save user starting...");
		if(user == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.saveUser(user);
		logger.info("user save successfully...");
		return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
	}
	
}
