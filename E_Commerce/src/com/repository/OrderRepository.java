package com.repository;

import java.util.ArrayList;
import java.util.List;

import com.model.Customer;
import com.model.Order;

public class OrderRepository {
	public static List<Order> orderList = new ArrayList<Order>();

	public static void checkOrders(Customer customer) {
		for (Order order : orderList) {
			if (order.getCustomerId() == customer.getCustomerId()) {
				System.out.println(order);
			}
		}

	}

	public static void cancelOrder(Customer customer) {
		for (Order order : orderList) {
			if (order.getCustomerId() == customer.getCustomerId()) {
			    if (order.getOrderStatus().equals("PLACED")) {
			        order.setOrderStatus("CANCELLED");

			        System.out.println();
			        System.out.println("+------------------------------------------------+");
			        System.out.println("|               ORDER CANCELLED                  |");
			        System.out.println("+------------------------------------------------+");
			        System.out.println("|       Your order has been cancelled.           |");
			        System.out.println("+------------------------------------------------+");

			    } else {
			        System.out.println();
			        System.out.println("+------------------------------------------------+");
			        System.out.println("|             CANNOT CANCEL ORDER                |");
			        System.out.println("+------------------------------------------------+");
			        System.out.println("|          There's no order  eligible for        |");
			        System.out.println("|                 cancellation.                  |");
			        System.out.println("+------------------------------------------------+");
			    }
			}
		}

	}

	public static void showOrders() {
		if (orderList.isEmpty()) {
			System.out.println("   Order List Are Empty   ");
		} else {
			for (Order order : orderList) {
				System.out.println(order);
			}
		}

	}
}
