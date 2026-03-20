package com.kh.chap02.encapsulation.model.vo;

import java.time.OffsetDateTime;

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
			
	private final long orderTime = System.currentTimeMillis();
	private String goodsName;
	private int goodsPrice;
	private int goodsMaxCount;
	private int goodsCurrentCount;
	
	public long getOrderTime() { //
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


	
}
	

