package com.springboot.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.ecommerce.dto.CustomerDto;
import com.springboot.ecommerce.dto.CustomerResponse;
import com.springboot.ecommerce.service.impl.CustomerService;
import com.springboot.ecommerce.utils.AppConstants;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	private CustomerService customerService;
	
	// create customer rest api's
	@PostMapping
	public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto customerDto){
		return new ResponseEntity<>(customerService.createCustomer(customerDto), HttpStatus.CREATED);	
	}
	
	// get all customers rest api's
	@GetMapping
	public ResponseEntity<CustomerResponse> getAllCustomers(
	        @RequestParam(value="pageNo", defaultValue=AppConstants.DEFAULT_PAGE_NUMBER, required=false) Integer pageNo,
	        @RequestParam(value="pageSize", defaultValue=AppConstants.DEFAULT_PAGE_SIZE, required=false) Integer pageSize,
	        @RequestParam(value="sortBy", defaultValue=AppConstants.DEFAULT_SORT_BY, required=false) String sortBy,
	        @RequestParam(value="sortDir", defaultValue=AppConstants.DEFAULT_SORT_DIRECTION,required = false) String sortDir
	) {
	    return new ResponseEntity<>(customerService.getAllCustomers(pageNo, pageSize, sortBy, sortDir), HttpStatus.OK);
	}
	
	// get customer by id rest api's
	@GetMapping("/{id}")
	public ResponseEntity<CustomerDto> getCustomerById(@PathVariable("id") Integer id){
		return new ResponseEntity<>(customerService.getCustomerById(id), HttpStatus.OK);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<CustomerDto> updateCustomer(
			@PathVariable("id") Integer id, @RequestBody CustomerDto customerDto){
		return new ResponseEntity<>(customerService.updateCustomer(id, customerDto), HttpStatus.OK);	
	}
	
	
	// delete customer by Id rest api's
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCustomerById(@PathVariable("id") Integer id){
		customerService.deleteCustomerById(id);
		return ResponseEntity.ok("Customer Deleted Successfully with Id: "+id);
	}

}
