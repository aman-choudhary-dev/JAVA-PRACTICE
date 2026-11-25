package com.l1;

public class Driver {
 public static void  main(String a[]) {
	// container which hold the integer value
	 int price[] = {500,50000,6005,4166,2561};
	 for(int index = 0 ; index < price.length ; index++) {
		 int currentPrice = price[index];
		 if(currentPrice > 1000) {
			 System.out.println("This price is greater than 1000 - > " + currentPrice);
		 }
	 }
}
}
