package lunchbill;

import java.util.ArrayList;

public class Menulist {  //Managing for OOP Menulist, Product price
	private ArrayList<FindLunchMenu> menus = new ArrayList<>();

	public Menulist() {
		addMenuToList("햄버거", 6000);
		addMenuToList("빅믹", 7400);
		addMenuToList("트리플치즈버거", 7990);
	}
	
	private void addMenuToList(String name, double price) {
		FindLunchMenu m = new FindLunchMenu();
		m.setFood(name);
		m.setFoodP(price);
		menus.add(m);
	}
		
		public ArrayList<FindLunchMenu> getMenus() {
	        return menus;
		
		
	}
        	 

}