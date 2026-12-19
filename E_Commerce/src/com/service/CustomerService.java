package com.service;

import java.util.Scanner;

import com.main.CustomerMenu;
import com.model.Customer;
import com.repository.CustomerRepository;

public class CustomerService {
	static int customerIdNo = 206;
	public static void doRegister(Scanner sc) {
		int customerId = customerIdNo++;
		System.out.println("Enter Customer Name");
		String customerName = sc.next();
		System.out.println("Enter Customer Email");
		String email = sc.next();
		System.out.println("Enter Customer Mobile No.");
		String mbNo = sc.next();
		System.out.println("Enter Address ");
		String address = sc.nextLine();
		CustomerRepository.customerList.put(customerId, new Customer(customerId , customerName , email , mbNo , address));
		System.out.println("Customer Got Added To The List");
	}
	public static void viewCustomers() {
		CustomerRepository.showCustomers();
	}
	public static int login(Scanner sc) {
		System.out.println("Enter Id");
		int id = sc.nextInt();
		System.out.println("Enter Name");
		String name = sc.next();
		if(CustomerRepository.validateLogin(id , name)) {
			CustomerMenu.LOGGED_IN = true;
			CustomerMenu.CURRENT_CUSTOMER = CustomerRepository.searchCustomer(id);
			return id;
		}
		return 0;		
	}
}
