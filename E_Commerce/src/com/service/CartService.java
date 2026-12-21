package com.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.exception.InsufficientStockException;
import com.model.CartItem;
import com.model.Customer;
import com.model.Order;
import com.model.Product;
import com.repository.CartRepository;
import com.repository.OrderRepository;
import com.repository.ProductRepository;

public class CartService {
//	static List<CartItem> list = new ArrayList<CartItem>();
	public static void addProduct(Scanner sc, Customer customer) {
		List<CartItem> list = new ArrayList<CartItem>();
		int n = 0;
		do {
			System.out.println();
			System.out.println("+------------------------------------------------+");
			System.out.println("|                  SHOPPING CART                 |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|                                                |");
			System.out.println("|    [1]  Add Product to Cart                    |");
			System.out.println("|    [2]  Back to Customer Menu                 |");
			System.out.println("|                                                |");
			System.out.println("+------------------------------------------------+");
			System.out.print("  Enter your choice : ");
			n = sc.nextInt();
			switch (n) {
			case 1:
				addInList(list, sc);
				break;
			case 2:
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|              CART UPDATED SUCCESSFULLY        |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|       Product has been added to your cart!     |");
				System.out.println("+------------------------------------------------+");
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|                  CART MENU CLOSED              |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|          Returning to Customer Menu...         |");
				System.out.println("+------------------------------------------------+");
				break;
			default:
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|                  INVALID INPUT                |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|       Please enter a valid menu option!        |");
				System.out.println("+------------------------------------------------+");
				System.out.print("  Enter your choice again : ");
				break;
			}
		} while (n != 2);
		CartRepository.cartItems.put(customer.getCustomerId(), list);
		customer.inCart = list; // will share the reference with the customer list now
//		list.clear();
	}

	static void addInList(List<CartItem> list, Scanner sc) throws InsufficientStockException {
		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                  ADD TO CART                  |");
		System.out.println("+------------------------------------------------+");
		System.out.print("  Enter Product ID : ");
		int id = sc.nextInt();
		for (Product p : ProductRepository.productList) {
			if (p.getProductId() == id) {
				System.out.print("  Enter Quantity   : ");
				int quantity = sc.nextInt();
				if (quantity > p.getQuantity()) {
					throw new InsufficientStockException("Quantity can't be more than stock");
				} else {
					list.add(new CartItem(p.getProductId(), p.getProductName(), p.getPrice(), quantity,
							quantity * p.getPrice()));
					p.setQuantity(p.getQuantity() - quantity); // will update the quantity of product
				}
			}
		}
	}

	public static void viewCart(Customer customer) {
		CartRepository.viewCart(customer);
	}

	public static void removeFromList(Customer customer  , Scanner sc) {
		if (OrderRepository.orderList.isEmpty()) {
		    System.out.println();
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|                  NO ORDERS                     |");
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|       You haven't placed any orders yet.       |");
		    System.out.println("+------------------------------------------------+");
		    return;
		} else {
			for(Order order : OrderRepository.orderList) {
				if (order.getCustomerId() == customer.getCustomerId()) {
				    if (order.getOrderStatus().equals("NO ORDER")) {
				        System.out.println();
				        System.out.println("+------------------------------------------------+");
				        System.out.println("|                  NO ORDERS                     |");
				        System.out.println("+------------------------------------------------+");
				        System.out.println("|       You haven't placed any orders yet.       |");
				        System.out.println("+------------------------------------------------+");
				        return;

				    } else if (order.getOrderStatus().equals("CANCELLED")) {
				        System.out.println();
				        System.out.println("+------------------------------------------------+");
				        System.out.println("|              ORDER ALREADY CANCELLED           |");
				        System.out.println("+------------------------------------------------+");
				        System.out.println("|   Products cannot be removed from a cancelled  |");
				        System.out.println("|   order.                                        |");
				        System.out.println("+------------------------------------------------+");
				        return;
				    }
				}
			}
		}
		viewCart(customer);
		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                 REMOVE FROM CART              |");
		System.out.println("+------------------------------------------------+");
		System.out.print("  Enter Product ID to remove : ");
		int id = sc.nextInt();
		CartRepository.removeProduct(id ,  customer);
		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|               CART UPDATED                     |");
		System.out.println("+------------------------------------------------+");
		viewCart(customer);
	
	}

}
