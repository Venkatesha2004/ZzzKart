package com.digital.app.userserviceimplementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.digital.app.entites.Category;
import com.digital.app.entites.Product;
import com.digital.app.entites.ProductImage;
import com.digital.app.userrepositories.CategoryRepository;
import com.digital.app.userrepositories.ProductImageRepository;
import com.digital.app.userrepositories.ProductRepository;
import com.digital.app.userservices.ProductServiceContract;
@Service
public class ProductService implements ProductServiceContract {
	private final ProductRepository productRepository;
	private final ProductImageRepository productImageRepository;
	private final CategoryRepository categoryRepository;

	public ProductService(ProductRepository productRepository, ProductImageRepository productImageRepository,
			CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.productImageRepository = productImageRepository;
		this.categoryRepository = categoryRepository;
	}

	@Override
	public List<Product> getProductByCategory(String categoryName) {
		// TODO Auto-generated method stub
		if (categoryName != null && !categoryName.isEmpty()) {
			Optional<Category> categoryOpt = categoryRepository.findByCategoryName(categoryName);
			if (categoryOpt.isPresent()) {
				Category category = categoryOpt.get();
				return productRepository.findByCategory_CategoryId(category.getCategoryId());
			} else {
				throw new RuntimeException("Category not found");

			}
		} else {
			return productRepository.findAll();
		}
	}

	@Override
	public List<String> getProductImages(Integer productId) {
		// TODO Auto-generated method stub
		List<ProductImage> productImages = productImageRepository.findByProduct_ProductId(productId);
		List<String> imageUrls = new ArrayList<>();
		for (ProductImage image : productImages)
			imageUrls.add(image.getImageUrl());

		return imageUrls;
	}

}
