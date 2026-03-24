package com.kh.chap02.model.vo;

public class FpsGame extends Game {
	private int stress;
	

	public FpsGame() {
		super();
	}

	public FpsGame(String gameName, String publisher,int stress) {
		super(gameName, publisher);
		this.stress = stress;
	}

	public int getStress() {
		return stress;
	}

	public void setStress(int stress) {
		this.stress = stress;
	}
	
	public String info() {
		return super.info() + "스트레스 지수" + stress;
	}

}
