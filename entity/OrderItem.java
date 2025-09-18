package com.mtd.EcomApp.entity;

public class OrderItem {
	private int qty;
	private float price;
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public OrderItem(int qty, float price) {
		super();
		this.qty = qty;
		this.price = price;
	}
	public OrderItem() {
		super();
	}
	@Override
	public String toString() {
		return "OrderItem [qty=" + qty + ", price=" + price + "]";
	}
	
	
	
}
