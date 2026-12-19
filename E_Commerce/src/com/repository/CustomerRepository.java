package com.repository;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.model.Customer;

public class CustomerRepository {
	public static Map<Integer, Customer> customerList = new HashMap<Integer, Customer>();
	static {
		customerList.put(201, new Customer(201, "Aman", "aman@gmail.com", "9876543210", "Indiranagar, BLR"));
		customerList.put(202, new Customer(202, "Rahul", "rahul@gmail.com", "9876543211", "Koramangala, BLR"));
		customerList.put(203, new Customer(203, "Priya", "priya@gmail.com", "9876543212", "Whitefield, BLR"));
		customerList.put(204, new Customer(204, "Sneha", "sneha@gmail.com", "9876543213", "HSR Layout, BLR"));
		customerList.put(205, new Customer(205, "Vikram", "vikram@gmail.com", "9876543214", "Jayanagar, BLR"));
	}
	public static Customer searchCustomer(int id) {
		Iterator<Map.Entry<Integer, Customer>> itr = customerList.entrySet().iterator();
		while (itr.hasNext()) {
			Map.Entry<Integer, Customer> entry = itr.next();
			if(entry.getValue().getCustomerId() == id) {
				return entry.getValue();
			}
		}
		return null;
	}
	public static void showCustomers() {
		Iterator<Map.Entry<Integer, Customer>> itr = customerList.entrySet().iterator();
		while (itr.hasNext()) {
			Map.Entry<Integer, Customer> entry = itr.next();
			System.out.println(entry.getValue().toString());
		}
	}

	public static boolean validateLogin(int id , String name) {
		Iterator<Map.Entry<Integer, Customer>> itr = customerList.entrySet().iterator();
		while (itr.hasNext()) {
			Map.Entry<Integer, Customer> entry = itr.next();
			if(entry.getKey() == id) {
				return true;
			}		
		}
		return false;
	}

}
