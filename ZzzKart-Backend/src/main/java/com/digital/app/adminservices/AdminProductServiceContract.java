package com.digital.app.adminservices;

import com.digital.app.entites.Product;

public interface AdminProductServiceContract {
public Product addProductWithImage(String name,String description,Double price,Integer stock,Integer categoryId,String imageUrl);
public void deleteProduct(Integer productId);
}
