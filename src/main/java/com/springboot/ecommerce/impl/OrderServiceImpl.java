package com.springboot.ecommerce.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.springboot.ecommerce.dto.OrderDto;
import com.springboot.ecommerce.entity.Customer;
import com.springboot.ecommerce.entity.Order;
import com.springboot.ecommerce.exceptions.ECommerceAPIException;
import com.springboot.ecommerce.exceptions.ResourceNotFoundException;
import com.springboot.ecommerce.repository.CustomerRepository;
import com.springboot.ecommerce.repository.OrderRepository;
import com.springboot.ecommerce.service.impl.OrderService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService{

	private OrderRepository orderRepository;
	
	private ModelMapper modelMapper;
	
	private CustomerRepository customerRepository;
	
	@Override
	public OrderDto createOrder(Integer customerId, OrderDto orderDto) {
		
		Order order = modelMapper.map(orderDto, Order.class);
		
		// retrieve customer entity by id;
		Customer customer = customerRepository.findById(customerId).orElseThrow(
				() -> new ResourceNotFoundException("Customer Not Found by Id: "+ customerId));
		
		// set customer to order entity
		order.setCustomer(customer);
		
		// save order entity to database
		Order newOrder = orderRepository.save(order);
		
		return modelMapper.map(newOrder, OrderDto.class);

	}

	@Override
	public List<OrderDto> getOrdersByCustomerId(Integer customerId) {
		
	    List<Order> orders = orderRepository.findByCustomerId(customerId);
		    return orders.stream()
		       .map(order -> modelMapper.map(order, OrderDto.class))
		       .collect(Collectors.toList());
		}

	@Override
	public OrderDto getOrderById(Integer customerId, Integer orderId) {
		
		// retrieve customer entity by id;
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not Found by Id: "+ customerId));
		
		// retrieve order by id
	    Order order = orderRepository.findById(orderId).orElseThrow(
	    		() -> new ResourceNotFoundException("Order Not Found with Id"+ orderId));
	    
	    if(!order.getCustomer().getId().equals(customer.getId())) {
	    	throw new ECommerceAPIException("Order does not belongs to customer");		
	    	}
	
	    return modelMapper.map(order, OrderDto.class);
		}

	@Override
	public OrderDto updateOrder(Integer customerId, Integer orderId, OrderDto orderDto) {		
		// retrieve customer entity by id;
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not Found by Id: "+ customerId));	
		
		// retrieve order by id
	    Order order = orderRepository.findById(orderId).orElseThrow(
	    		() -> new ResourceNotFoundException("Order Not Found with Id"+ orderId));
	    
	    if(!order.getCustomer().getId().equals(customer.getId())) {
	    	throw new ECommerceAPIException("Order does not belongs to customer");		
	    	} 
		
	    order.setProductName(orderDto.getProductName());
	    order.setTotalAmount(orderDto.getTotalAmount());;
	    order.setShippingAddress(orderDto.getShippingAddress());
	    order.setPaymentMethod(orderDto.getPaymentMethod());
	    
	    /// save update order detail
	    Order updatedOrder = orderRepository.save(order);
	    return modelMapper.map(updatedOrder, OrderDto.class);
	    
		}

	@Override
	public void deleteOrder(Integer customerId, Integer orderId) {
		
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not Found by Id: "+ customerId));	
		
		// retrieve order by id
	    Order order = orderRepository.findById(orderId).orElseThrow(
	    		() -> new ResourceNotFoundException("Order Not Found with Id"+ orderId));
	    
	    if(!order.getCustomer().getId().equals(customer.getId())) {
	    	throw new ECommerceAPIException("Order does not belongs to customer");		
	    	} 
		orderRepository.delete(order);
		
		}
	}


