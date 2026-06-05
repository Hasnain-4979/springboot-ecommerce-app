package com.springboot.ecommerce.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {
	
	private List<CustomerDto> content;
	
	private Integer pageNo;
	
	private Integer pageSize;
	
	private Long totalElem;
	
	private Integer totalPages;
	
	private Boolean last;
		
}
