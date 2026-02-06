package com.digital.app.userservices;

import java.util.List;

import com.digital.app.entites.Product;

public interface ProductServiceContract {
	public List<Product> getProductByCategory(String categoryName);
	public List<String> getProductImages(Integer productId);

}
