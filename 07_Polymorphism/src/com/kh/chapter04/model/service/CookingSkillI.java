package com.kh.chapter04.model.service;
// 	Interface
//
//  구체 클래스
//  추상 클래스
//  인터페이스

// - 추상클래스보다 더 강한 규칙성, 강제성을 가짐.
// - 인터페이스에 필드로 작성하면 상수필드
// - 메소드 작성 시 default를 붙이지 않으면 abstarct 메소드
// - 인터페이스는 다중 구현을 허용함 
// - 무조건 구현해야 하는 기능이 있을 경우	인터페이스를 설계해서 사용법만 만들어주고 구현하는 쪽에서 실체화하게 만듬 > 오버라이딩
// - 추상클래스 / 인터페이스
// - 필드 / 공통메소드 > 재사용하기 위함
// - 인터페이스는 기능의 구현을 강제하기 위한 용도


public interface CookingSkillI {
	
	int NUM = 15;
	
	
	void makeDopbap();
	
	default void close() {
		System.out.println("가게 문 닫아요 GTFO");
		//default로 공통 수행 동작은 해당 메소드로 구현
	}

}
