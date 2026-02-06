package com.digital.app.usercontrollers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digital.app.entites.User;
import com.digital.app.userservices.OrderServiceContract;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderServiceContract orderService;

	public OrderController(OrderServiceContract orderService) {
		super();
		this.orderService = orderService;
	}
	@GetMapping
	public ResponseEntity<Map<String,Object>> getOrdersForUser(HttpServletRequest request){
		try {
			User authenticatedUser=(User)request.getAttribute("authenticatedUser");
			Map<String,Object> response=orderService.getOrdersForUser(authenticatedUser);
			return ResponseEntity.ok(response);
		} catch(IllegalAccessError e) {
			return ResponseEntity.status(400).body(Map.of("error",e.getMessage()));
		}
		catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Map.of("error","An unexpected error occurred"));
		}
	}
}
