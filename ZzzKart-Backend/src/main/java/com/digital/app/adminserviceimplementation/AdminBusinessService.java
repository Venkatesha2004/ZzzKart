package com.digital.app.adminserviceimplementation;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.digital.app.adminservices.AdminBusinessServiceContract;
import com.digital.app.entites.Order;
import com.digital.app.entites.OrderItem;
import com.digital.app.userrepositories.OrderItemRepository;
import com.digital.app.userrepositories.OrderRepository;
import com.digital.app.userrepositories.ProductRepository;

@Service
public class AdminBusinessService implements AdminBusinessServiceContract {
	private final OrderItemRepository orderItemrepository;
	private final OrderRepository orderRepositary;
	private final ProductRepository productRepository;

	public AdminBusinessService(OrderItemRepository orderItemrepository, OrderRepository orderRepositary,
			ProductRepository productRepository) {
		super();
		this.orderItemrepository = orderItemrepository;
		this.orderRepositary = orderRepositary;
		this.productRepository = productRepository;
	}

	@Override
	public Map<String, Object> calculateMonthlyBusiness(int month, int year) {
		// TODO Auto-generated method stub
		List<Order> successfullOrders = orderRepositary.findSuccessfulOrdersByMounthAndYear(month, year);

		return calculateBusinessMetrics(successfullOrders);
	}

	@Override
	public Map<String, Object> calculateDailyBusiness(LocalDate date) {
		// TODO Auto-generated method stub
		List<Order> successfullOrders = orderRepositary.findSuccessfulOrdersByDate(date);
		return calculateBusinessMetrics(successfullOrders);
	}

	@Override
	public Map<String, Object> calculateYearlyBusiness(int year) {
		// TODO Auto-generated method stub
		List<Order> successfullOrders = orderRepositary.findSuccessfulOrdersByYear(year);
		return calculateBusinessMetrics(successfullOrders);
	}

	@Override
	public Map<String, Object> calculateOverallBusiness() {
		// TODO Auto-generated method stub-
		List<Order> successfullOrders = orderRepositary.findByAll();
        return calculateBusinessMetrics(successfullOrders);
	}

	@Override
	public Map<String, Object> calculateBusinessMetrics(List<Order> orders) {
		// TODO Auto-generated method stub
		double totalRevenue = 0.0;
		Map<String, Integer> categorySales = new HashMap<>();
		for (Order order : orders) {
			totalRevenue += order.getTotalAmount().doubleValue();
			List<OrderItem> items = orderItemrepository.findByOrderld(order.getOrderId());
			for (OrderItem item : items) {
				String categoryName = productRepository.findCategoryNameByProductId(item.getProductId());
				categorySales.put(categoryName, categorySales.getOrDefault(categoryName, 0) + item.getQuantity());
			}
		}
		Map<String, Object> metrics = new HashMap<>();
		metrics.put("totalRevenue", totalRevenue);
		metrics.put("categorySales", categorySales);

		return metrics;
	}

}
