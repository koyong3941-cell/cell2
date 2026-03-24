package com.kh.chap02.model.vo;

public class AosGame extends Game{
private int characterCount;
	// 부모 <> 자식 클래스
	// 슈퍼 <> 자식 클래스
	// 상위 <> 하위 클래스

	
	
	public AosGame() {
		super();
	}
	public AosGame(String gameName, String publisher, int characterCount) {
		super(gameName, publisher);
		this.characterCount = characterCount;
	}

	public int getCharacterCount() {
		return characterCount;
	}

	public void setCharacterCount(int characterCount) {
		this.characterCount = characterCount;
	}

	

}
