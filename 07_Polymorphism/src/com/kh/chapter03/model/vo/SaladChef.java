package com.kh.chapter03.model.vo;



public class SaladChef extends Chef {
	public SaladChef(String name) {
		super(name);
	}
		@Override
		public void cooking() {
			System.out.println("샐러드를 튀겨요");
		}
		
	
	

}
