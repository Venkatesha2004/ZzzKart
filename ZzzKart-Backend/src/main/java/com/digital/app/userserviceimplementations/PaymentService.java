package com.digital.app.userserviceimplementations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.digital.app.entites.Cart_items;
import com.digital.app.entites.Order;
import com.digital.app.entites.OrderItem;
import com.digital.app.enums.OrderStatus;
import com.digital.app.userrepositories.CartItemRepository;
import com.digital.app.userrepositories.OrderItemRepository;
import com.digital.app.userrepositories.OrderRepository;
import com.digital.app.userservices.PaymentServiceContract;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentService implements PaymentServiceContract {
	private final OrderRepository orderRepository;
	private final OrderItemRepository orderItemRepository;
	private final CartItemRepository cartRepository;
	@Value("${razorpay.key_id}")
	private String razorpayKeyId;
	@Value("${razorpay.key_secret}")
	private String razorpayKeySecret;

	public PaymentService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
			CartItemRepository cartRepository) {
		super();
		this.orderRepository = orderRepository;
		this.orderItemRepository = orderItemRepository;
		this.cartRepository = cartRepository;
	}

	@Override
	public String createOrder(int userId, BigDecimal totalAmount, List<OrderItem> cartItems)throws RazorpayException {
		// TODO Auto-generated method stub
		System.out.println("ID len=" + razorpayKeyId+"**");
		System.out.println("SECRET len=" + razorpayKeySecret+"**");

		System.out.println("ID len=" + razorpayKeyId.length()+"**");
		System.out.println("SECRET len=" + razorpayKeySecret.length()+"**");

		RazorpayClient razorpayClient=new RazorpayClient(razorpayKeyId,razorpayKeySecret);
		var orderRequest = new JSONObject();
		orderRequest.put("amount", totalAmount.multiply(BigDecimal.valueOf(100)).intValue());
		orderRequest.put("currency","INR");
		orderRequest.put("receipt","txn_"+System.currentTimeMillis());

		// Create Razorpay order
		com.razorpay.Order razorpayOrder = razorpayClient.orders.create(orderRequest);

		// Save order details in the database
		Order order = new Order();
		order.setOrderId(razorpayOrder.get("id"));
		order.setUserId(userId);
		order.setTotalAmount(totalAmount);
		order.setStatus(OrderStatus.PENDING);
		order.setCreatedAt(LocalDateTime.now());
		orderRepository.save(order);

		return razorpayOrder.get("id");
	}

	@Override
	public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature, int userId) {
		// TODO Auto-generated method stub
		try {
			JSONObject attributes=new JSONObject();
			attributes.put("razorpay_order_id", razorpayOrderId);
			attributes.put("razorpay_payment_id", razorpayPaymentId);
			attributes.put("razorpay_signature",razorpaySignature);
			boolean isSignatureValid=com.razorpay.Utils.verifyPaymentSignature(attributes, razorpayKeySecret);
			if(isSignatureValid) {
				Order order=orderRepository.findById(razorpayOrderId).orElseThrow(()-> new RuntimeException("Order not found"));
				order.setStatus(OrderStatus.SUCCESS);
				order.setUpdatedAt(LocalDateTime.now());
				orderRepository.save(order);
				List<Cart_items> cartItems =cartRepository.findCartItemsWithProductDetails(userId);
	
				for(Cart_items cartItem: cartItems) {
					OrderItem orderItem=new OrderItem();
					orderItem.setOrder(order);
					orderItem.setProductId(cartItem.getProduct().getProductId());
					orderItem.setQuantity(cartItem.getQuantity());
					orderItem.setPricePerUnit(cartItem.getProduct().getPrice());
					orderItem.setTotalPrice(cartItem.getProduct().getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
					orderItemRepository.save(orderItem);
				}
				
				cartRepository.deleteAllCartItemsByUserId(userId);
				return true;
			}
			else {
				return false;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}
}
