package com.digital.app.userrepositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.digital.app.entites.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{
	@Query("SELECT oi FROM OrderItem oi WHERE oi.order.orderId = :orderId")
	List<OrderItem> findByOrderld(String orderId);

	@Query("SELECT oi FROM OrderItem oi WHERE oi.order.userId = :userId AND oi.order.status = 'SUCCESS'")
	List<OrderItem> findSuccessfulOrderltemsByUserId(int userId);
}
