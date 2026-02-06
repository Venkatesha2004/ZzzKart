package com.digital.app.userserviceimplementations;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.digital.app.entites.User;
import com.digital.app.userrepositories.UserRepository;
import com.digital.app.userservices.UserServiceContract;
@Service
public class UserService implements UserServiceContract {
private final UserRepository userRepository;
private final BCryptPasswordEncoder passwordEncoder;
public UserService(UserRepository userRepository) {
	super();
	this.userRepository = userRepository;
	this.passwordEncoder = new BCryptPasswordEncoder();
}
@Override
public User registaredUser(User user) {
	// TODO Auto-generated method stub
	if(userRepository.findByUsername(user.getUsername()).isPresent()) {
		throw new RuntimeException("User is already taken");
	}
	if(userRepository.findByEmail(user.getEmail()).isPresent()) {
		throw new RuntimeException("Email is already registered");
	}
	user.setPassword(passwordEncoder.encode(user.getPassword()));
	return userRepository.save(user);
}


}
