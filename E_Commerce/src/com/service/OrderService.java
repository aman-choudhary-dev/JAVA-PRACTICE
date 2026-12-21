package com.service;

import java.time.LocalDate;

import com.model.CartItem;
import com.model.Customer;
import com.model.Order;
import com.repository.OrderRepository;

public class OrderService {

    static int orderIdNo = 1;

    public static void placeOrder(Customer customer) {
    	if (customer.inCart.isEmpty()) {
    	    System.out.println();
    	    System.out.println("+------------------------------------------------+");
    	    System.out.println("|                   CART EMPTY                  |");
    	    System.out.println("+------------------------------------------------+");
    	    System.out.println("|          Your cart has no products yet.        |");
    	    System.out.println("|          Add some products to continue!        |");
    	    System.out.println("+------------------------------------------------+");
    	    return;
    	}
        int totalAmount = calculateTotalAmount(customer);
        String today = LocalDate.now().toString();

        OrderRepository.orderList.add(
            new Order(orderIdNo++, customer.getCustomerId(),
                customer.inCart, totalAmount, "PLACED", today)
        );

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|               ORDER PLACED SUCCESSFULLY       |");
        System.out.println("+------------------------------------------------+");
        System.out.println("|  Your order has been placed successfully.      |");
        System.out.println("|  Total Amount : Rs. " + totalAmount);
        System.out.println("+------------------------------------------------+");
    }

    static int calculateTotalAmount(Customer customer) {

        int totalAmount = 0;

        for (CartItem cartItem : customer.inCart) {
            totalAmount += cartItem.getTotalPrice();
        }

        return totalAmount;
    }

    public static void viewOrder(Customer customer) {
    	if(customer.inCart.isEmpty()) {
    		System.out.println();
    	    System.out.println("+------------------------------------------------+");
    	    System.out.println("|                   CART EMPTY                   |");
    	    System.out.println("+------------------------------------------------+");
    	    System.out.println("|          Your haven't placed order yet !       |");
    	    System.out.println("+------------------------------------------------+");
    	    return;
    	}
        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                  MY ORDERS                    |");
        System.out.println("+------------------------------------------------+");

        OrderRepository.checkOrders(customer);
    }

    public static void cancelOrder(Customer customer) {

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                 CANCEL ORDER                  |");
        System.out.println("+------------------------------------------------+");

        OrderRepository.cancelOrder(customer);
    }

    public static void showOrder() {

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                  ALL ORDERS                   |");
        System.out.println("+------------------------------------------------+");

        OrderRepository.showOrders();
    }
}