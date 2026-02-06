package com.digital.app.adminserviceimplementation;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.digital.app.adminservices.AdminUserServiceContract;
import com.digital.app.entites.User;
import com.digital.app.userrepositories.JWTTokenRepository;
import com.digital.app.userrepositories.UserRepository;
@Service
public class AdminUserService implements AdminUserServiceContract {
private final UserRepository userRepository;
private final JWTTokenRepository jwtRepository;
public AdminUserService(UserRepository userRepository, JWTTokenRepository jwtRepository) {
	super();
	this.userRepository = userRepository;
	this.jwtRepository = jwtRepository;
}
@Override
	public User modifyUser(Integer userId, String username, String email, String role) {
		// TODO Auto-generated method stub
	      Optional<User> userOption=userRepository.findById(userId);
	      if(userOption.isEmpty()) {
	    	  throw new IllegalArgumentException("User not found");
	      }
	 User existingUser =userOption.get();
	 if(username!=null && !username.isEmpty()) {
		 existingUser.setUsername(username);
	 }
	 if(email!=null && !email.isEmpty()) {
		 existingUser.setEmail(email);
	 }
	 if(role!=null && !role.isEmpty()) {
		 try {
		 existingUser.setRole(com.digital.app.enums.Role.valueOf(role));
	 } catch(IllegalArgumentException e) {
		 throw new IllegalArgumentException("Invalid role:"+role);
	 }
	 }
		 jwtRepository.deleteByUserld(userId);
		 return userRepository.save(existingUser);
	
}
@Override
	public User getUserById(Integer userId) {
		// TODO Auto-generated method stub
		return userRepository.findById(userId).orElseThrow(()-> new IllegalArgumentException("User with"+userId+"not found"));
	}
}
