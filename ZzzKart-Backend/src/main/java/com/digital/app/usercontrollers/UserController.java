package com.digital.app.usercontrollers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digital.app.dtosanddaos.UserDao;
import com.digital.app.entites.User;
import com.digital.app.userservices.UserServiceContract;
@RestController
@RequestMapping("/api/users")

@CrossOrigin(
		  origins = "http://localhost:5173",
		  allowCredentials = "true"
		)
public class UserController {
private UserServiceContract userService;

public UserController(UserServiceContract userService) {
	super();
	this.userService = userService;
}
@PostMapping("/register")
public ResponseEntity<?> registarUser(@RequestBody User user){
	try {
		User registeredUser=userService.registaredUser(user);
		return ResponseEntity.ok(Map.of("message","User registered successfully","user",new UserDao (registeredUser.getUserId(),registeredUser.getUsername(),registeredUser.getEmail(),registeredUser.getRole().toString())));
	} catch(RuntimeException e) {
		return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));
	}
}
}
