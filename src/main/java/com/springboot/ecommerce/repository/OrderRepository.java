package com.springboot.ecommerce.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.ecommerce.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{
	
    List<Order> findByCustomerId(Integer customerId); 

	
}
