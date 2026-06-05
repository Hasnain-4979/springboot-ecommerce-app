package com.springboot.ecommerce.impl;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.springboot.ecommerce.dto.CustomerDto;
import com.springboot.ecommerce.dto.CustomerResponse;
import com.springboot.ecommerce.entity.Customer;
import com.springboot.ecommerce.exceptions.ResourceNotFoundException;
import com.springboot.ecommerce.repository.CustomerRepository;
import com.springboot.ecommerce.service.impl.CustomerService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService{
	
	private CustomerRepository customerRepository;
	private ModelMapper modelMapper;

	@Override
	public CustomerDto createCustomer(CustomerDto customerDto) {
		
		/// Convert DTO to Entity
		Customer customer = modelMapper.map(customerDto,Customer.class);
		
		Customer newCustomer = customerRepository.save(customer);
		
		/// Convert Entity to DTO
		return modelMapper.map(newCustomer, CustomerDto.class);
	}

	
	public CustomerResponse getAllCustomers(Integer pageNo, Integer pageSize, String sortBy, String sortDir) {
		
	Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) 
				? Sort.by(sortBy).ascending() 
				: Sort.by(sortBy).descending();
		
	Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

	Page<Customer> customers = customerRepository.findAll(pageable);
	
	List<Customer> listOfCustomers = customers.getContent();

	List<CustomerDto> content = listOfCustomers.stream().map(customer -> modelMapper.map(customer, CustomerDto.class))
								.collect(Collectors.toList());
		 
		CustomerResponse customerResponse = new CustomerResponse();
		customerResponse.setContent(content);
		customerResponse.setPageNo(pageNo);
	    customerResponse.setPageSize(pageSize);
		customerResponse.setTotalElem(customers.getTotalElements());
		customerResponse.setTotalPages(customers.getTotalPages());
		customerResponse.setLast(customers.isLast());
		return customerResponse;
				
	}

	@Override
	public CustomerDto getCustomerById(Integer customerId) {
		
		Customer customer = customerRepository.findById(customerId).orElseThrow(
					() -> new ResourceNotFoundException("Customer not found with Id: "+ customerId));
	
		return modelMapper.map(customer, CustomerDto.class);
	}

	@Override
	public CustomerDto updateCustomer(Integer customerId, CustomerDto customerDto) {
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not found with Id: "+ customerId));	
		
		customer.setCustomerName(customerDto.getCustomerName());
		customer.setEmail(customerDto.getEmail());
		customer.setAddress(customerDto.getAddress());
		
		// save new customer in the db
		Customer updatedCustomer = customerRepository.save(customer);
		
		// convert entity to map
		return modelMapper.map(updatedCustomer, CustomerDto.class);
		
	}

	@Override
	public void deleteCustomerById(Integer customerId) {
		Customer customer = customerRepository.findById(customerId).orElseThrow(
				() -> new ResourceNotFoundException("Customer Not found with Id: "+ customerId));
		
		customerRepository.deleteById(customerId);
		
	}
}







