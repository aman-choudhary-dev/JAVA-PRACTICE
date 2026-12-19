package com.service;

import java.time.LocalDate;

import com.model.CartItem;
import com.model.Customer;
import com.model.Order;
import com.repository.OrderRepository;

public class OrderService {
	static int orderIdNo = 1;
	static String[] statuses = {"PLACED","CONFIRMED","SHIPPED","DELIVERED","CANCELLED"};
	public static void placeOrder(Customer customer) {
		int totalAmount = calculateTotalAmount(customer);
		String today = LocalDate.now().toString(); // WIll Fetch date and toString will convert it into string to save it 
		OrderRepository.orderList.add(new Order(orderIdNo++ , customer.getCustomerId() , customer.inCart , totalAmount , statuses[0] , today));
		System.out.println("Order Successfully Placed");
		
	}
	static int calculateTotalAmount(Customer customer) {
		int totalAmount = 0;
		for(CartItem cartItem : customer.inCart) {
			totalAmount += cartItem.getTotalPrice();
		}
		return totalAmount;
	}
	public static void viewOrder(Customer customer) {
		OrderRepository.checkOrders(customer);
		
	}
}
