package com.kh.chap03.model.vo;

public class KakaoWebtoon extends Webtoon {
	
	private boolean isFree;
	
	public KakaoWebtoon(){
		super();
	}

	public KakaoWebtoon(String title, String author, String day, boolean isFree) {
		super(title, author, day);
		this.isFree = isFree;

	}
	
	

}
