package com.tap.model;

public class OrderItem {
	private int orderItemId;
	private int orderId;
	private int quantity;
	private int totalAmount;
	
	
	public OrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public OrderItem(int orderItemId, int orderId, int quantity, int totalAmount) {
		super();
		this.orderItemId = orderItemId;
		this.orderId = orderId;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
	}
	public OrderItem(int orderId, int quantity, int totalAmount) {
		
		this.orderId = orderId;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
	}
	
	public int getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}
	
		@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", quantity=" + quantity
				+ ", totalAmount=" + totalAmount + "]";
	}

}
