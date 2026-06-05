package com.springboot.ecommerce.dto;

import lombok.Data;

@Data
public class OrderDto {
	
	private Integer id;
	
	private String productName;
	
	private String totalAmount;
	
	private String shippingAddress;
	
	private String paymentMethod;

}
