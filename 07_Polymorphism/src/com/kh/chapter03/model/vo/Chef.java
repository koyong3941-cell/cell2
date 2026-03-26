package com.kh.chapter03.model.vo;

// 클래스 내부에 추상메소드를 한개라도 적용하는 순간
// 클래스 또한 접근제한자 뒤에서 abstract 키워드를 붙여서 추상 클래스로 정의되어야 함.
// - > 추상메소드가 존재하지 않더라도 추상 클래스로 정의할 수 있음.
// 해당 클래스를 구체적으로 구현된 상태는 아닌 것 같다 > 추상클래스로 선언.	

public abstract class Chef {
	private String name;
	
	public Chef(String name) {
		this.name = name;
	}
	
	// 추상화 > 추상 메소드
	// "abstract"<==> "implements"
	public abstract void cooking();
	
	
	
	public void breakTime(){
		System.out.println("쉬는시간");
}
	
		
	
	
}
