package com.digital.app.userserviceimplementations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.digital.app.entites.OrderItem;
import com.digital.app.entites.Product;
import com.digital.app.entites.ProductImage;
import com.digital.app.entites.User;
import com.digital.app.userrepositories.OrderItemRepository;
import com.digital.app.userrepositories.ProductImageRepository;
import com.digital.app.userrepositories.ProductRepository;
import com.digital.app.userservices.OrderServiceContract;
@Service
public class OrderService implements OrderServiceContract{
private final OrderItemRepository orderItemRepository;
private final ProductRepository productRepository;
private final ProductImageRepository productImagerepositary;
public OrderService(OrderItemRepository orderItemRepository, ProductRepository productRepository,
		ProductImageRepository productImagerepositary) {
	super();
	this.orderItemRepository = orderItemRepository;
	this.productRepository = productRepository;
	this.productImagerepositary = productImagerepositary;
}
@Override
	public Map<String, Object> getOrdersForUser(User user) {
		// TODO Auto-generated method stub
	     
	     Map<String,Object> response =new HashMap<>();
	     response.put("username", user.getUsername());
	     response.put("role", user.getRole());
	     List<OrderItem> orderItems=orderItemRepository.findSuccessfulOrderltemsByUserId(user.getUserId());
	     List<Map<String, Object>>  products=new ArrayList<>();
	     for(OrderItem item:orderItems) {
	    	Product product=productRepository.findById(item.getProductId()).orElse(null);
	    	if(product == null) {
	    		continue;
	    	}
	    	List<ProductImage> images=productImagerepositary.findByProduct_ProductId(product.getProductId());
	    	String imageUrl=images.isEmpty()?null:images.get(0).getImageUrl();
	    	Map<String,Object> productDetails=new HashMap<>();
	    	productDetails.put("order_id",item.getOrder().getOrderId());
	    	productDetails.put("quantity",item.getQuantity());
	    	productDetails.put("total_price",item.getTotalPrice());
	    	productDetails.put("image_url",imageUrl);
	    	productDetails.put("product_id",product.getProductId());
	    	productDetails.put("name",product.getName());
	    	productDetails.put("description",product.getDescription());
	    	productDetails.put("price_per_unit",item.getPricePerUnit());
	    	
	    	products.add(productDetails);
	     }
	     response.put("products", products);
	     
		return response;
	}

}
