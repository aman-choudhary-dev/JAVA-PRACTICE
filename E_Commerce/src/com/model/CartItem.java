package com.model;

public class CartItem {
	private int productId;
	private String productName;
	private int price; // price per product
	private int quantity;
	private int totalPrice; // total no. of quantity price 

	public CartItem(int productId, String productName, int price, int quantity, int totalPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.totalPrice = totalPrice;
	}
	@Override
	public String toString() {
	    return "| ID : " + productId +
	           " | Product Name : " + productName +
	           " | Price : Rs. " + price +
	           " | Quantity : " + quantity +
	           " | Total Price : Rs. " + totalPrice + " |";
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}

}
