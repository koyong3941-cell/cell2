package com.kh.chapter03.run;

import com.kh.chapter03.controller.Cooking;
import com.kh.chapter03.controller.CookingController;
import com.kh.chapter03.controller.Pasta;
import com.kh.chapter03.model.vo.Chef;
import com.kh.chapter03.model.vo.MainChef;
import com.kh.chapter03.model.vo.SaladChef;

public class Run {
	public static void main(String[] args) {
		
		MainChef mc = new MainChef("이승철");
		SaladChef sc = new SaladChef("아무개");
		
		
		// Chef c = new Chef();
		// 추상 클래스로 선언되었기 때문에 객체 생성 불가
		
		Chef[] c = {mc, sc};
		
		for(int i = 0; i < c.length; i++) {
			c[i].cooking();
		}
		
		CookingController pc = new CookingController();
		pc.pastaCooking(); //CookingController 클래스에 의존
		
		Cooking cook = new Pasta();
		cook.cooking(); //Cooking 클래스에 의존
		// 소프트웨어 개발자들의 목표
		// 코드 수정이 쉬움, 기능추가가 쉬움, 기능 교체도 쉬움
		
		// 메모장에 적혀 있는  일기를 콘솔창에 출력 > 입력
		// 정보 export > 출력
		
	}
	
}
