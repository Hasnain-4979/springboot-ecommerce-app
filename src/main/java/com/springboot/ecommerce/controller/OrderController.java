package com.springboot.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.ecommerce.dto.OrderDto;
import com.springboot.ecommerce.service.impl.OrderService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/apis")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/customers/{customerId}/orders")
    public ResponseEntity<OrderDto> createOrder(
            @PathVariable Integer customerId,
            @RequestBody OrderDto orderDto) {

        return ResponseEntity.ok(
                orderService.createOrder(customerId, orderDto)
        );
    }

    @GetMapping("/customers/{customerId}/orders")
    public ResponseEntity<List<OrderDto>> getOrdersByCustomerId(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(
                orderService.getOrdersByCustomerId(customerId)
        );
    }

    @GetMapping("/customers/{customerId}/orders/{orderId}")
    public ResponseEntity<OrderDto> getOrderById(
            @PathVariable Integer customerId,
            @PathVariable Integer orderId) {

        return ResponseEntity.ok(
                orderService.getOrderById(customerId, orderId)
        );
    }
    
    /// update order rest API
    @PutMapping("/customers/{customerId}/orders/{id}")
    public ResponseEntity<OrderDto> updateOrder(
    		@PathVariable("customerId") Integer customerId, 
    		@PathVariable("id") Integer orderId, 
    		@RequestBody OrderDto orderDto){
    	    
    	 return new ResponseEntity<>(orderService.updateOrder(customerId, orderId, orderDto), HttpStatus.OK);
    }
    
    /// delete order by id rest API
    @DeleteMapping("/customers/{customerId}/orders/{id}")
    public ResponseEntity<String> deleteOrder(
    	@PathVariable("customerId") Integer customerId,
    	@PathVariable("id") Integer orderId){
    	orderService.deleteOrder(customerId, orderId);	
    	return ResponseEntity.ok("Order Deleted Successfully: "+orderId);
    	
    }

}