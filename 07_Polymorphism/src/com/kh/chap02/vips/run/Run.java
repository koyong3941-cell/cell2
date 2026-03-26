package com.kh.vips.run;

import com.kh.vips.model.vo.Duli;
import com.kh.vips.model.vo.Hong;
import com.kh.vips.model.vo.Ko;
import com.kh.vips.model.vo.Lee;

public class Run {
		
	public static void main(String[] args) {
		System.out.println("VIPS has just begun");
		
		/* // 1단계
		
		Lee lee = new Lee("이승철");
		Hong hong = new Hong("홍길동");
		Ko	ko = new Ko("고길동");
		Duli duli = new Duli("둘리");
		
		// 2단계 
		
		MainChef[] mains = {new  MainChef("홍길동"), new MainChef("둘리")};
	
		SaladChef[] salads = {new  SaladChef("홍길동"), new SaladChef("둘리")};
		
		for(int i = 0; i <mains.length; i++) {
			mains[i].beefCooking();
			mains[i].breakTime();}
		for(int i = 0; i <salads.length; i++) {
			salads[i].saladCooking();
			salads[i].breakTime();} */
		
		// 3단계 다형성 적용 파트
		Chef[] chef = {new  MainPartChef("홍길동"), new MainPartChef("둘리"),
					new  SaladPartChef("이승철"), new SaladPartChef("고길동")
			};
		for(int i = 0; i <chef.length; i++) {
			chef[i].cooking();
			chef[i].breakTime();}
		for(int i = 0; i <chef.length; i++) {
			chef[i].cooking();
			chef[i].breakTime();}
		
	}
	
}

