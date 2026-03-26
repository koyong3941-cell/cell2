package com.kh.vips.run;

public class SaladPartChef extends Chef {

	
	public SaladPartChef(String name) {
		super(name);	
	}
		
	@Override
	public void cooking() {
		System.out.println(getName() + "샐러드 요리 시작");
	}
	public void breakTime() {
		System.out.println(getName() + "쉬는 시간");
	
}
}