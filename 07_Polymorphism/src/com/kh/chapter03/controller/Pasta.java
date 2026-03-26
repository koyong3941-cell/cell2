package com.kh.chapter03.controller;

public class Pasta extends Cooking{
	
	public Pasta() {
		super();
	
	}

	public void pastaCooking(){
	System.out.println("파스타 방출");}

	@Override
	public void cooking() {
	pastaCooking();	
		
	}

}
