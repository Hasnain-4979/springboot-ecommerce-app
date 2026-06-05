package com.springboot.ecommerce.service.impl;

import com.springboot.ecommerce.dto.CustomerDto;
import com.springboot.ecommerce.dto.CustomerResponse;

public interface CustomerService {
	CustomerDto createCustomer(CustomerDto customerDto);
		
    CustomerResponse getAllCustomers(Integer pageNo, Integer pageSize, String sortBy, String sortDir);
	
	CustomerDto getCustomerById(Integer customerId);
	
	CustomerDto updateCustomer(Integer customerId, CustomerDto customerDto);
	
	void deleteCustomerById(Integer customerId);
	
}
