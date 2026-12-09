package com.Set.TreeSet.L1;
/**
 * Class need to implements Comparable to be able to make the class compare two object to add it on a tree
 * implementing comapreTo() method is necessary for it
 * 
 * it check return value and based on that it shift the node to left or right
 * 
 * Note imp - > when one side start to grow larger in height ( double the other side ) then the rotation will happen and the root of the tree will 
 * change following the principle that lower data are on the left and larger datas on the right
 * 
 * If we try to add custom classes on the tress set it will try to call compareTo method which is in comparable interface if we 
 * haven't implemented it then it will the method which it doesn't even know about and it will throw ClassCastException
 */
public class Product implements Comparable<Product> {
	String productName;
	String productType;
	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}
	/**
	 * comparteTo method will call and return int based on that it get sorted and added to red black tree which is self balancing tree
	 */
	@Override
	public int compareTo(Product p) {
		System.out.println("comparing " + this.productName + " against " + p.productName  + " diff -> " + this.productName.compareTo(p.productName) );
		return this.productName.compareTo(p.productName);
	}
}
