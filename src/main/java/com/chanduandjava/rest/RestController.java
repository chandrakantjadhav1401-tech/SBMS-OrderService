package com.chanduandjava.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.chanduandjava.entity.Order;

@org.springframework.web.bind.annotation.RestController
public class RestController {
	
	
	@GetMapping("/order/{orderId}")
	public Order getOrder(@PathVariable int orderId)
	{
		Order order=new Order();
		order.setOrderId(orderId);
		order.setName("Laptop");
		order.setPrice(90000.0);
		order.setQty(2);
		
		return order;
		
	}

}
