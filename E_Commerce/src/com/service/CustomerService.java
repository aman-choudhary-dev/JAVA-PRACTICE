package com.service;

import java.util.Scanner;

import com.exception.CustomerNotFoundException;
import com.main.CustomerMenu;
import com.model.Customer;
import com.repository.CustomerRepository;

public class CustomerService {

    static int customerIdNo = 206;

    public static void doRegister(Scanner sc) {

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|               CUSTOMER REGISTRATION            |");
        System.out.println("+------------------------------------------------+");

        int customerId = customerIdNo++;

        System.out.print("  Enter Customer Name       : ");
        String customerName = sc.next();

        System.out.print("  Enter Customer Email      : ");
        String email = sc.next();

        System.out.print("  Enter Customer Mobile No. : ");
        String mbNo = sc.next();

        System.out.print("  Enter Address             : ");
        String address = sc.nextLine();

        CustomerRepository.customerList.put(customerId,
                new Customer(customerId, customerName, email, mbNo, address));

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|            REGISTRATION SUCCESSFUL             |");
        System.out.println("+------------------------------------------------+");
        System.out.println("|  Customer ID : " + customerId);
        System.out.println("|  Welcome! Your account has been created.       |");
        System.out.println("+------------------------------------------------+");
    }

    public static void viewCustomers() {

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                  CUSTOMER LIST                 |");
        System.out.println("+------------------------------------------------+");

        CustomerRepository.showCustomers();
    }

    public static void login(Scanner sc) throws CustomerNotFoundException {

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                   CUSTOMER LOGIN              |");
        System.out.println("+------------------------------------------------+");

        System.out.print("  Enter Customer ID   : ");
        int id = sc.nextInt();

        System.out.print("  Enter Customer Name : ");
        String name = sc.next();

        if (CustomerRepository.validateLogin(id, name)) {

            CustomerMenu.LOGGED_IN = true;
            CustomerMenu.CURRENT_CUSTOMER = CustomerRepository.searchCustomer(id);

            System.out.println();
            System.out.println("+------------------------------------------------+");
            System.out.println("|                 LOGIN SUCCESSFUL               |");
            System.out.println("+------------------------------------------------+");
            System.out.println("|       Welcome back to our E-Commerce Store!    |");
            System.out.println("+------------------------------------------------+");
        }else {
        	throw new CustomerNotFoundException("Couldn't find the customer");
        }

        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                  LOGIN FAILED                  |");
        System.out.println("+------------------------------------------------+");
        System.out.println("|       Invalid Customer ID or Customer Name.   |");
        System.out.println("|              Please try again.                 |");
        System.out.println("+------------------------------------------------+");
    }
}