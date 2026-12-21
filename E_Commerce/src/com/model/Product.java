package com.model;

public class Product {
	private Integer productId;
	private String productName;
	private String category;
	private int price;
	private int quantity;
	private String brand;

	public Product(Integer productId, String productName, String category, int price, int quantity, String brand) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.brand = brand;
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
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
	
	@Override
	public String toString() {
	    return "| ID : " + productId +
	           " | Name : " + productName +
	           " | Price : Rs. " + price +
	           " | Qty : " + quantity +
	           " | Category : " + category + " |";
	}

}
