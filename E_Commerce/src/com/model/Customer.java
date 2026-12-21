package com.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
	private Integer customerId;
	private String customerName;
	private String email;
	private String mbNo;
	private String address;
	public List<CartItem> inCart = new ArrayList<CartItem>();

	public void viewCart() {
		for(CartItem cartItem : inCart) {
			System.out.println(cartItem.toString());
		}
	}
	public Customer(Integer customerId, String customerName, String email, String mbNo, String address) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.email = email;
		this.mbNo = mbNo;
		this.address = address;
	}
	@Override
	public String toString() {
	    return "| ID : " + customerId +
	           " | Name : " + customerName +
	           " | Email : " + email +
	           " | Mobile : " + mbNo +
	           " | Address : " + address + " |";
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMbNo() {
		return mbNo;
	}

	public void setMbNo(String mbNo) {
		this.mbNo = mbNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}
