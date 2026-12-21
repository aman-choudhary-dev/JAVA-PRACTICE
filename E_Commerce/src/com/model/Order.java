package com.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
	private int orderId ;
	private Integer customerId;
	public  List<CartItem> items = new ArrayList<CartItem>();
	private int totalAmount;
	private String orderStatus = "NO ORDER";
	private String orderDate;

	public Order(int orderId, Integer customerId, List<CartItem> cartItems,int totalAmount, String orderStatus, String orderDate) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.items = cartItems;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}
	@Override
	public String toString() {
	    return "\n+------------------------------------------------+" +
	           "\n|                  ORDER DETAILS                 |" +
	           "\n+------------------------------------------------+" +
	           "\n|  Order ID     : " + orderId +
	           "\n|  Customer ID  : " + customerId +
	           "\n|  Order Status : " + orderStatus +
	           "\n|  Order Date   : " + orderDate +
	           "\n+------------------------------------------------+" +
	           "\n|  ORDER ITEMS                                   |" +
	           "\n+------------------------------------------------+" +
	           "\n" + items +
	           "\n+------------------------------------------------+" +
	           "\n|  Total Amount : Rs. " + totalAmount +
	           "\n+------------------------------------------------+";
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

}
