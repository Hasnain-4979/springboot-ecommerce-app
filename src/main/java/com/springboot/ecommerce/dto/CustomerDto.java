package com.springboot.ecommerce.dto;

import java.util.Set;

import lombok.Data;

@Data
public class CustomerDto {
	
	private Integer id;
	
	private String customerName;
	
	private String email;
	
	private String address;
	
	private Set<OrderDto> order;
}
