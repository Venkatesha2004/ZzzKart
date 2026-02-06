package com.digital.app.userservices;

import java.util.Map;

import com.digital.app.entites.User;

public interface CartItemServiceContract {
public void addToCart(User user,int productId,int quantity);
public Map<String, Object> getCartItems(User athenticatedUser);
public void updateCartItemQuantity(User athenticatedUser, int productId, int quantity);
public void deleteCartItem(User athenticatedUser, int productId);
public int getCartItemCount(int userId);
}
