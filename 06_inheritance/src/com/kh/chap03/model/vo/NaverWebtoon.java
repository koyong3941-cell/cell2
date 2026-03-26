package com.kh.chap03.model.vo;

public class NaverWebtoon extends Webtoon{
		private String paymentMethod;
		
		public NaverWebtoon() {
			super();
		}
		public NaverWebtoon(String title, String author, String day, String paymentMethod) {
			super(title, author, day);
			this.paymentMethod = paymentMethod;
		}
		public String getPaymentMethod() {
			return paymentMethod;
		}
		public void setPaymentMethod(String paymentMethod) {
			this.paymentMethod = paymentMethod;
		}
	

}
