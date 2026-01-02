package com.tap.model;


import java.time.LocalDate;

public class Order {
	private int orderId;
	private int userId;
	private int restaurantId;
	private String address;
	private String paymentMode;
	private String status;
	private String  order_date;
	private int total_amount;
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(int orderId, int userId, int restaurantId, String address, String paymentMode, String status,String order_date,
			int total_amount) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.address = address;
		this.paymentMode = paymentMode;
		this.status = status;
		this.order_date =order_date;
		this.total_amount = total_amount;
	}
	public Order( int userId, int restaurantId, String address, String paymentMode, String status,
			int total_amount) {

		
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.address = address;
		this.paymentMode = paymentMode;
		this.status = status;
		
		this.total_amount = total_amount;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getOrder_date() {
		return order_date;
	}
	public void setOrder_date(String order_date) {
		this.order_date = order_date;
	}
	public int getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(int total_amount) {
		this.total_amount = total_amount;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", address="
				+ address + ", paymentMode=" + paymentMode + ", status=" + status + ", order_date=" + order_date
				+ ", total_amount=" + total_amount + "]";
	}
	
	
	
	
}
