package com.digital.app.admincontrollers;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digital.app.adminservices.AdminUserServiceContract;
import com.digital.app.entites.User;

@RestController
@CrossOrigin(
		  origins = "http://localhost:5173",
		  allowCredentials = "true"
		)
@RequestMapping("/admin/user")
public class AdminUserController {
private final AdminUserServiceContract userService;

public AdminUserController(AdminUserServiceContract userService) {
	super();
	this.userService = userService;
}
@PutMapping("/modify")
public ResponseEntity<?> modifyUser(@RequestBody Map<String,Object> userRequest){
	try{
		Integer userId=(Integer) userRequest.get("userId");
		String username=(String) userRequest.get("username");
		String email=(String) userRequest.get("email");
		String role=(String) userRequest.get("role");
		User updatedUser=userService.modifyUser(userId, username, email, role);
		return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
	} catch(IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	} catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
	}
}
@GetMapping("/getbyid")
public ResponseEntity<?> getUserById(@RequestParam int userId){
	try {
		//Integer userId=userRequest.get("userId");
		System.out.println("******************* get user");
		User user=userService.getUserById(userId);
		System.out.println("user"+user.getUsername());
		return ResponseEntity.status(HttpStatus.OK).body(user);
	} catch(IllegalArgumentException e) {
		System.out.println("wrong");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	} catch(Exception e) {
		System.out.println("wrong");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
		
	}
}
}
