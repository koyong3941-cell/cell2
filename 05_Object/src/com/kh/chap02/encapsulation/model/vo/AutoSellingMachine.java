package com.kh.chap02.encapsulation.model.vo;

public class AutoSellingMachine {
			// 필드(Field)부
			/* 객체가 받을 수 있는 속성을 기술하는 부분.
			 * 값을 담는 부분
			 *  필드 == 멤버 변수
			 * 
			 * 
			 * 객체들이 가져야 할 공통적인 속성을 기술해 놓는 것 */
	// 자판기에 필요한 것
	// 자판기 메뉴 : 상품명, 상품 가격, 재고(max 수량)
	// 자판기 시스템 : 현재 상태, 냉장고 온도, 포스기 온/오프라인 여부, UI 시간 표출
	// 캡슐화 (encapsulation)
	// Dependency(의존) 관계
	// getter setter 라는 메소드 구현하기
	// 
	
	// 
	/* setter 만들기 규칙	
	 * 객체의 속성값 기록 및 수정하는 기능의 메소드, setter()
	 * setter메소드는 외부에서 접근이 가능해야 하기 때문에	접근제한자 public을 이용
	 * set필드명으로 식별자를 작성하며 cammelCase를 꼭 지켜야함
	 * price필드 값을 set할 수 있는 메소드 구현 
	 * 반환 타입을 void로 설정하여 전체 setter가 바뀌지 않고 지역변수만 바뀔 수 있게 의도
	 * ex (int price) 매개변수를 설정해야함.
	 * 인스턴스 변수(Heap) 과 매개변수(Stack)을 this.blah = blah;로 변경(this.blah = blah;를 blah 내용을 객체 내부의 진짜 창고(this.blah)로 옮긴다.
	 * 하나의 메서드는 하나의 기능만을 수행해야 한다.(SRP: 단일 책임 원칙)
	 * 
	 * public(클래스 밖에서도 공유한다) void(클래스 밖에서 set만하기 때문에 반환이 필요 X)
	 * 인스턴스 변수(Heap) 과 매개변수(Stack)을 this.blah = blah;로 변경(this.blah = blah; > blah 내용을 객체 내부의 진짜 창고(this.blah)로 옮긴다.
	 
	 /* getter 만들기 규칙
	 *	get+필드명, 카멜 케이스로 지음
	 *	public int getGoodsMaxCount() {
	 *	return goodsMaxCount;
	 *	메서드 getGoodsMaxCount 호출한 곳으로 goodsMaxCount를 돌려줌(return) *메서드 > 특정 자료형만 수행할 수 있는 기능.
	 *
	 */ 
	
	
	
			
	private final long orderTime = System.currentTimeMillis();
	private String goodsName;
	private int goodsPrice;
	private int goodsMaxCount;
	private int goodsCurrentCount;

	public long getOrderTime() { // 시간
		return orderTime; 
	}
	public String getGoodsName() {
		return goodsName;
	}
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	public int getGoodsPrice() {
		return goodsPrice;
	}
	public void setGoodsPrice(int goodsPrice) {
		this.goodsPrice = goodsPrice;
	}
	public int getGoodsMaxCount() {
		return goodsMaxCount;
	}
	public void setGoodsMaxCount(int goodsMaxCount) {
		this.goodsMaxCount = goodsMaxCount;
	}
	public int getGoodsCurrentCount() {
		return goodsCurrentCount;
	}
	public void setGoodsCurrentCount(int goodsCurrentCount) {
		this.goodsCurrentCount = goodsCurrentCount;
	}
	public void checkAmount() {
		System.out.println("재고는 총 " + goodsCurrentCount+ "개 입니다.");
	}
	public void sellingAmount() {
		goodsCurrentCount -= 1;
	}
	public void insert() {
		goodsCurrentCount += 3;
	}
	public void openMachine() {
		checkAmount();
		sellingAmount();
		insert();
		
	}

}

	

