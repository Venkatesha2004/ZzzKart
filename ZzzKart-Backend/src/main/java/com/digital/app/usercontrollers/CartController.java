package com.digital.app.usercontrollers;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digital.app.entites.User;
import com.digital.app.userrepositories.UserRepository;
import com.digital.app.userservices.CartItemServiceContract;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin(
		  origins = "http://localhost:5173",
		  allowCredentials = "true"
		)
@RequestMapping("/api/cart")
public class CartController {
CartItemServiceContract cartService;
UserRepository userRepository;


public CartController(CartItemServiceContract cartService, UserRepository userRepository) {
	super();
	this.cartService = cartService;
	this.userRepository = userRepository;
}

@PostMapping("/add")
public ResponseEntity<?> addToCart(@RequestBody Map<String,Object> request,HttpServletRequest req){
	User user=(User) req.getAttribute("authenticatedUser");
	String username=(String) request.get("username");
	System.out.println(request.get("productId"));
	int productId = (Integer)request.get("productId");
	//int productId = ((Number) request.get("productId")).intValue();

	int quantity=request.containsKey("quantity")?(int)request.get("quantity"):1;
	cartService.addToCart(user, productId, quantity);
	return ResponseEntity.status(HttpStatus.CREATED).build();
}


	@GetMapping("/items")
	public ResponseEntity<Map<String, Object>> getCartItems(HttpServletRequest request) {
		// Fetch user by username to get the userId
		User user = (User) request.getAttribute("authenticatedUser");

		// Call the service to get cart items for the user
		Map<String, Object> cartItems = cartService.getCartItems(user);
		return ResponseEntity.ok(cartItems);

	}

	@PutMapping("/update")
	public ResponseEntity<Void> updateCartItemQuantity(@RequestBody Map<String, Object> request) {
		String username = (String) request.get("username");
		int productId = (int) request.get("productId");
		int quantity = (int) request.get("quantity");

		
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

		cartService.updateCartItemQuantity(user, productId, quantity);
		return ResponseEntity.status(HttpStatus.OK).build();
	}

	@DeleteMapping("/delete")
	public ResponseEntity<Void> deleteCartItem(@RequestBody Map<String, Object> request) {
		String username = (String) request.get("username");
		int productId = (int) request.get("productId");

		
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

		cartService.deleteCartItem(user, productId);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@GetMapping("/items/count")
	public ResponseEntity<Integer> getCartItemCount(HttpServletRequest request) {
		User user = (User) request.getAttribute("authenticatedUser");
		Integer count = cartService.getCartItemCount(user.getUserId());
		//System.out.println(count+" count***");
		return ResponseEntity.ok(count);
	}

}
