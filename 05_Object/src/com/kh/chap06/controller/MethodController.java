package com.kh.chap06.controller;

public class MethodController {

	// 메소드(Method) == 멤버 함수
	//
	// 프로그래밍 언어에서의 함수 : 특정 작업을 수행하기 위해서 만들어진 블록
	// 1. 재사용성
	// 2. 모듈화
	//
	// 객체지향 프로그래밍에서의 함수(메서드) : 객체가 수행할 수 있는 행동을 정의한 코드 블록
	// ☆★ 특정 	자료형에서만 사용이 가능한 함수 ★☆
	// 
	//[표현법]
	// 접근제한자 예약어 반환형 메소드식별자(매개변수자료형 매개변수식별자){
	// 수행할 코드	
	// return 반환값;
	// }
	// 생략 가능한 것 : 예약어, 매개변수, return 문(반환 타입이 void인 경우)
	// 반환형 : return 시 반환할 값이 있을 경우 반환할 값의 자료형
	// 메소드 호출 시 전달 인자값 > 매개변수의 자료형 및 개수가 정확히 일치해야함
	//
	// 정수값 두개를 받아서 더하기 결과를 반환해주는 기능 만들고 싶다 >
	// method signature
	public int add(int a, int b){	// method body
		return a+b; // return value
	}
	
	// 1. 매개변수 X, 반환값 X
	public void method1() { //출력용 메소드
		System.out.println("출력용 메소드");
		
	}
	
	// 2. 매개변수 X, 반환값 O
	public String method2() { //getter 메소드
		return "필드값";
		
	}
	/* 3. 매개변수 O, 반환값 X
		public void setMethod3(String name) { //getter 메소드
			this.name = name;
			
		} */
	
	// 4. 매개변수 O, 반환값 O
	public int method4(int num) {
		return num += 99	;
		
	}
	
	
}
