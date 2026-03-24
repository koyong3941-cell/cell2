package com.kh.chap03.Model.vo;

import java.time.OffsetDateTime;

public class Receipt {
	// 가격, 결제방법, 상점명, 결제일시
	
	
	private int price;
	private String payment;
	private String storeName;
	public OffsetDateTime date = OffsetDateTime.now();
	
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getPayment() {
		return payment;
	}
	public void setPayment(String payment) {
		this.payment = payment;
	}
	public String getStoreName() {
		return storeName;
	}
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	public OffsetDateTime getDate() {
		return date;
	}
	public void setDate(String date2) {
		this.date = date2;
	}
	

}
