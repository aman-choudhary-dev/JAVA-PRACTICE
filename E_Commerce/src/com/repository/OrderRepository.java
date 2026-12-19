package com.repository;

import java.util.ArrayList;
import java.util.List;

import com.model.Customer;
import com.model.Order;

public class OrderRepository {
	public static List<Order> orderList = new ArrayList<Order>();

	public static void checkOrders(Customer customer) {
		for(Order order : orderList) {
			if(order.getCustomerId() == customer.getCustomerId()) {
				System.out.println(order);
			}
		}
		
	}
}
