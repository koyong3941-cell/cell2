package com.kh.chap02.run;

import com.kh.chap02.model.vo.AosGame;
import com.kh.chap02.model.vo.FpsGame;
import com.kh.chap02.model.vo.RpgGame;

public class Run {

	public static void main(String[] args) {
		
		AosGame ag = new AosGame("롤", "라이엇", 171);	
		FpsGame fg = new FpsGame("서든어택", "넷마블", 99);
		RpgGame rg = new RpgGame("아무개", "아무개컴퍼니", 55);
		
		System.out.println(ag.info() + "\n" + fg.info() + "\n" + rg.info());	
	}
	
	
}
