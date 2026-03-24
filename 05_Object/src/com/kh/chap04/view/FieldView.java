package com.kh.chap04.view;

import com.kh.chap04.controller.FieldController;

public class FieldView {
	
	public void check(){
		FieldController fc = new FieldController();
		// FieldController로 fc 지역변수 선언
		// 객체 생성(new 키워드 만났을때)
		// 생성된 객체의 주소값을 대입
		System.out.println(fc.global);
		
		fc.checkVariable(1	); // checkVariable 호출 >> parameter 호출 및 초기화
		
		System.out.println(fc.global);
	
	}

}

/*
// AccessModifier(접근제한자/접근제어자)
 * public > 어디서든,같은 패키지 클래스 내부 접근 가능
 * 
 * protected > 같은 패키지면 무조건 접근 가능
 * 			 > 다른 패키지라면 상속구조적인 클래스에서만 접근 가능
 * 
 * default(package friendly) > 접근제한자를 붙이지 않은 상태, 나랑 같은 패키지에서 접근 가능 
 * 
 * private > 클래스 내부에서만 접근 가능 
 * 
 * 
 * 
 * 
 * */
