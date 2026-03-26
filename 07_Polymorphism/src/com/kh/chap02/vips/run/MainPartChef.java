package com.kh.vips.run;

public class MainPartChef extends Chef {


	public MainPartChef(String name){
		super(name);	
	}
	@Override
	public void cooking() {
		System.out.println(getName() + "beef 요리 시작");
	}
	public void breakTime() {
		System.out.println(getName() + "쉬는 시간");

}
}