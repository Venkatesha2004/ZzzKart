package com.digital.app.adminserviceimplementation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.digital.app.adminservices.AdminProductServiceContract;
import com.digital.app.entites.Category;
import com.digital.app.entites.Product;
import com.digital.app.entites.ProductImage;
import com.digital.app.userrepositories.CategoryRepository;
import com.digital.app.userrepositories.ProductImageRepository;
import com.digital.app.userrepositories.ProductRepository;
@Service
public class AdminProductService implements AdminProductServiceContract {
private final ProductRepository productRepository;
private final ProductImageRepository productImageRepository;
private final CategoryRepository categoryRepository;
public AdminProductService(ProductRepository productRepository, ProductImageRepository productImageRepository,
		CategoryRepository categoryRepository) {
	super();
	this.productRepository = productRepository;
	this.productImageRepository = productImageRepository;
	this.categoryRepository = categoryRepository;
}
@Override
	public Product addProductWithImage(String name, String description, Double price, Integer stock, Integer categoryId,
			String imageUrl) {
		// TODO Auto-generated method stub
	Optional<Category>  category=categoryRepository.findById(categoryId);
	if(category.isEmpty()) {
		throw new IllegalArgumentException("Invalid category Id");
	}
	Product newProduct=new Product(name, description, BigDecimal.valueOf(price), stock, category.get(), LocalDateTime.now(), LocalDateTime.now());
	Product savedProduct=productRepository.save(newProduct);
	if(imageUrl!=null && imageUrl.isEmpty()) {
		ProductImage newProductImage=new ProductImage(savedProduct, imageUrl);
		productImageRepository.save(newProductImage);
	}
	
		return savedProduct;
	}
@Override
	public void deleteProduct(Integer productId) {
		// TODO Auto-generated method stub
		if(!productRepository.existsById(productId)) {
			throw new IllegalArgumentException("Product not found");
		}
		productImageRepository.deleteById(productId);
		productRepository.deleteById(productId);
	
	}
}
