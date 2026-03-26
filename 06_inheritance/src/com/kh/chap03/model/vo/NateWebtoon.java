package com.kh.chap03.model.vo;

public class NateWebtoon {
	// 보이지 않는 extends ojbect 있음
	private String title;
	private String author;	
	
	
	
	public NateWebtoon(String title, String author) {
		super();
		this.title = title;
		this.author = author;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
	
	//	Overriding
	// - 자식 클래스에서 상속 받고 있는 부모클래스의 메소드를 재정의(다시씀) 하는 것
	// - ! 자식 클래스에 존재하는 오버라이딩 된 메소드가 우선권을 가져 호출됨.
	// ※ 오버라이딩 성립 조건
	// 1. 부모 클래스의 메서드 명과 동일해야함.	
	// 2. 매개변수가 똑같아야함.
	// 3. 반환형이 동일해야함.
	// 4. 접근제한자 형식이 부모 메서드보다 같거나 넓어야함.
	// 
	// --개발자끼리 암묵적인 약속 : 오버라이딩한 메소드는 반드시 @override 애노테이션을 붙여줘야 함
	// 애노테이션이 존재하지 않더라도 오버라이딩을 구현하는 것에는 문제가 없음
	// 1. 누가봐도 오버라이딩인줄 알게하자.
	// 2. 그래야 실수를 줄일 수 있음
	//


	@Override
	public String toString() {
		return "NateWebtoon [title=" + title + ", author=" + author + "]";
	}
	
}
