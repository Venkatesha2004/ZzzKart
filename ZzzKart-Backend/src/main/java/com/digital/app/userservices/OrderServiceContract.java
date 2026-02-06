package com.digital.app.userservices;

import java.util.Map;

import com.digital.app.entites.User;

public interface OrderServiceContract {
	public Map<String, Object> getOrdersForUser(User user);
}
