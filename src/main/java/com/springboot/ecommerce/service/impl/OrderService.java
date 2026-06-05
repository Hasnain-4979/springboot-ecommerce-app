package com.springboot.ecommerce.service.impl;

import java.util.List;

import com.springboot.ecommerce.dto.OrderDto;

public interface OrderService {
	OrderDto createOrder(Integer customerId, OrderDto orderDto);
	
	List<OrderDto> getOrdersByCustomerId(Integer customerId);
	
	OrderDto getOrderById(Integer customerId, Integer orderId);
	
	OrderDto updateOrder(Integer customerId, Integer orderId, OrderDto orderDto);		
	
	void deleteOrder(Integer customerId, Integer orderId);

}

