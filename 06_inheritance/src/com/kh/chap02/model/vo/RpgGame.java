package com.kh.chap02.model.vo;

public class RpgGame extends Game {
	private int maxLevel;

	public RpgGame() {
		super();
	}

	public RpgGame(String gameName, String publisher, int maxLevel) {
		super(gameName, publisher);
		this.maxLevel = maxLevel;
	}

	public int getMaxLevel() {
		return maxLevel;
	}

	public void setMaxLevel(int maxLevel) {
		this.maxLevel = maxLevel;
	}
	
	public String info(){
		return super.info() + ", 최대 레벨" + maxLevel;
	} // 메서드 상속 후 재정의 시 자식의 표출 우선 순위가 높음


}
