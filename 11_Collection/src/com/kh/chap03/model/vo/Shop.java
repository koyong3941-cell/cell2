package com.kh.chap03.model.vo;

public class Shop {
	private String name;
	private String menu;
	private int price;
	
	public Shop(String name, String menu, int price) {
		super();
		this.name = name;
		this.menu = menu;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMenu() {
		return menu;
	}

	public void setMenu(String menu) {
		this.menu = menu;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Shop [name=" + name + ", menu=" + menu + ", price=" + price + "]";
	}
	// 우리가 해야할 일
	// 필드의 값이 동일하다면 equals와 hashCode()를 오버라이딩해서 동일한 결과 값이 출력되도록 구현
	@Override
	public boolean equals(Object obj) {
		Shop shop = (Shop)obj;
		if(this.price == price &&
			this.name.equals(shop.name) && this.menu.equals(shop.menu)	
				) { return true;
			
		}
		return false;
	}
	@Override
	public int hashCode() {
		return(name+menu+price).hashCode();
		
		
	} 
	
	
	
	
	
	
	
	
	
}
