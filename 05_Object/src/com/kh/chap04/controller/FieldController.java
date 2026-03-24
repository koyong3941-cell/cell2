package com.kh.chap04.controller;

/* 필드 == 멤버변수 == 인스턴스 변수 == 속성
 * 
 * 클래스를 구성하는 요소 중 하나, 데이터를 저장하는 역할(변수)
 * 클래스 블록 안에 존재
 * 
 * 
 * 필드(멤버변수, 인스턴스 변수) 생성시점 > new 키워드를 이용해 해당 객체를 생성하는 순간 할당(heap)
 * 	소멸시점 > 객체가 소멸될 때, GC이 동작을 안 하면 OOM(Out Of Memory) 발생
 * 
 *
 * static필드(클래스 변수)	
 * static이라는 예약어가 붙어있는 필드
 * 생성 시점 > static 필드 호출 시점 Metaspace(static)에 올라감
 * 소멸 시점 > 프로그램이 종료되면 소멸 > ClassLoader를 gc가 소멸시키는 시점
 * 
 * 지역 변수
 * 생성시점 > 특정 영역 ({}) 내부에 선언되어야 할당됨.(Stack)
 * 소멸시점 > 특정 영역 ({})가 종료될 때 > Stack 메모리 영역에서 소멸하는 시점
 * 
 */
public class FieldController {
	
public int global; // 필드
	
public static String str = "static"; // 공유의 목적이 강함.(고정상수)	
	
public static final String JAVA_VERSION = "21";
	
	// static : 프로그램 전체에서 공유
	// final : 절대 못 바꿈
	// 무조건 선언과 동시에 초기화를 진행해야 함.
	
	public void checkVariable(int parameter) {
		
		int local = 1; // 지역변수
		
		System.out.println(global); //필드
		System.out.println(local); // 지역변수
		System.out.println(parameter); // 매개변수
			
	}
	
}
