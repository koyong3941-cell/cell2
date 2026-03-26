package com.kh.chap01.model.vo;

public class Child1 extends Parent {
	private int n;
	
	public Child1() {}

	public Child1(int n) {
		super();
		this.n = n;
	}
	
	public void printChild1() {
		System.out.println("자식1 클래스");
		
		}

	@Override
	public void print() {
		System.out.println("자식1 클래스(오버라이드)");
	}
	

	

}
