package com.digital.app.userserviceimplementations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.digital.app.entites.Cart_items;
import com.digital.app.entites.Product;
import com.digital.app.entites.ProductImage;
import com.digital.app.entites.User;
import com.digital.app.userrepositories.CartItemRepository;
import com.digital.app.userrepositories.ProductImageRepository;
import com.digital.app.userrepositories.ProductRepository;
import com.digital.app.userrepositories.UserRepository;
import com.digital.app.userservices.CartItemServiceContract;

@Service
public class CartItemService implements CartItemServiceContract {

	public final ProductRepository productRepository;
	public final CartItemRepository cartItemRepositary;
	public final UserRepository userRepository;
	public final ProductImageRepository productImageRepository;

	public CartItemService(ProductRepository productRepository, CartItemRepository cartItemRepositary,
			UserRepository userRepository, ProductImageRepository productImageRepository) {
		super();
		this.productRepository = productRepository;
		this.cartItemRepositary = cartItemRepositary;
		this.userRepository = userRepository;
		this.productImageRepository = productImageRepository;
	}

	@Override
	public void addToCart(User user, int productId, int quantity) {
		// TODO Auto-generated method stub
		Product product1 = productRepository.findById(productId)
				.orElseThrow(() -> new RuntimeException("message:productid not found "));
		Optional<Cart_items> existingItem = cartItemRepositary.findByUserAndProduct(user.getUserId(), productId);
		if (existingItem.isPresent()) {
			Cart_items cartItem = existingItem.get();
			cartItem.setQuantity(cartItem.getQuantity() + quantity);
			cartItemRepositary.save(cartItem);
		} else {
			Cart_items newItem = new Cart_items(user, product1, quantity);
			cartItemRepositary.save(newItem);
		}
	}

	@Override
	public Map<String, Object> getCartItems(User athenticatedUser) {
		// Fetch the cart items for the user with product details
		List<Cart_items> cartItems = cartItemRepositary.findCartItemsWithProductDetails(athenticatedUser.getUserId());

		// Create a response map to hold the cart details
		Map<String, Object> response = new HashMap<>();

		response.put("username", athenticatedUser.getUsername());
		response.put("role", athenticatedUser.getRole().toString());

		// List to hold the product details
		List<Map<String, Object>> products = new ArrayList<>();
		int overallTotalPrice = 0;

		for (Cart_items cartItem : cartItems) {
			Map<String, Object> productDetails = new HashMap<>();

			// Get product details
			Product product = cartItem.getProduct();

			// Fetch product images
			List<ProductImage> productImages = productImageRepository.findByProduct_ProductId(product.getProductId());
			String imageUrl = (productImages != null && !productImages.isEmpty()) ? productImages.get(0).getImageUrl()
					: "default-image-url";

			// Populate product details
			productDetails.put("product_id", product.getProductId());
			productDetails.put("image_url", imageUrl);
			productDetails.put("name", product.getName());
			productDetails.put("description", product.getDescription());
			productDetails.put("price_per_unit", product.getPrice());
			productDetails.put("quantity", cartItem.getQuantity());
			productDetails.put("total_price", cartItem.getQuantity() * product.getPrice().doubleValue());

			// Add to products list
			products.add(productDetails);

			// Update overall total price
			overallTotalPrice += cartItem.getQuantity() * product.getPrice().doubleValue();
		}

		// Prepare the final cart response
		Map<String, Object> cart = new HashMap<>();
		cart.put("products", products);
		cart.put("overall_total_price", overallTotalPrice);

		response.put("cart", cart);

		return response;
	}

	@Override
	public void updateCartItemQuantity(User athenticatedUser, int productId, int quantity) {
		User user = userRepository.findById(athenticatedUser.getUserId())
				.orElseThrow(() -> new IllegalArgumentException("User not found"));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new IllegalArgumentException("Product not found"));

		// Fetch cart item for this userId and productId
		Optional<Cart_items> existingItem = cartItemRepositary.findByUserAndProduct(athenticatedUser.getUserId(),
				productId);

		if (existingItem.isPresent()) {
			Cart_items cartItem = existingItem.get();
			if (quantity == 0) {
				deleteCartItem(athenticatedUser, productId);
			} else {
				cartItem.setQuantity(quantity);
				cartItemRepositary.save(cartItem);
			}
		}
	}

	@Override
	public void deleteCartItem(User athenticatedUser, int productId) {
		User user = userRepository.findById(athenticatedUser.getUserId())
				.orElseThrow(() -> new IllegalArgumentException("User not found"));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new IllegalArgumentException("Product not found"));

		cartItemRepositary.deleteCartItem(athenticatedUser.getUserId(), productId);
	}

	@Override
	public int getCartItemCount(int userId) {
		int count = cartItemRepositary.countTotalItems(userId);
		return count;
	}

}
