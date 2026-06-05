package com.springboot.ecommerce.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table( name = "ORDERS_TBL")
public class Order{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column( name = "PRODUCT_NAME")
	private String productName;
	
	@Column( name = "TOTAL_AMOUNT")
	private String totalAmount;
	
	@Column( name = "SHIPPING_ADDRESS")
	private String shippingAddress;
	
	@Column( name = "PAYMENT_METHOD")
	private String paymentMethod;
	
	@ManyToOne( fetch = FetchType.LAZY)
	@JoinColumn( name = "CUSTOMER_ID", nullable = false)
	private Customer customer;
	
}










