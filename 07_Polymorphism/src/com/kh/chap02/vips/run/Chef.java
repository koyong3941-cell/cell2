package com.kh.vips.run;

public class Chef {
	private String name;
	
	
	
	public Chef(String name) {
		this.name = name;
	}
	public void cooking() {
		System.out.println(name + "샐러드 요리 시작");
	}
	public void breakTime() {
		System.out.println(name + "쉬는 시간");
	}
	public String getName() {
		return name;
	}

	
}
