package com.kh.chap01.model.vo;

public class Child2 extends Parent {
	private int z;
	
	public Child2() {}

	public Child2(int z) {
		super();
		this.z = z;
	}
	
	public void printChild2() {
		System.out.println("자식2 클래스");	
		}

	@Override
	public void print() {
		System.out.println("자식1 클래스(오버라이드)");
		
	}
	
	public String toString() {
		return "Child2 [z=" + z + "]";
	}
	
	
}
