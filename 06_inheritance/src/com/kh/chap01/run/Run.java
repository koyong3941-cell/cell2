package com.kh.chap01.run;

import com.kh.chap01.model.vo.AosGame;
import com.kh.chap01.model.vo.FpsGame;
import com.kh.chap01.model.vo.Rpg;

public class Run {
	// 게임
	public static void main(String[] args) {

		Rpg rg = new Rpg("와우", "블리자드", 80);
		AosGame ag = new AosGame("롤", "라이엇", 172);
		FpsGame fg = new FpsGame("배틀그라운드","블루홀", 100.00);
		
		System.out.println(rg.info()+ag.info()+fg.info());

	}

}
/*  상속의 이론적 이야기
 * 	
 * 클래스마다 중복된 코드를 하나하나 기술하다보면 	유지보수 측면에서 비효율적임
 * 
 * 상속이라는 개념을 적용하면
 * 매 클래스마다 중복된 필드, 메소드들을
 * 단 하나의 클래스로 만들어두고 
 * 해당 클래스를 상속 받아서 중복을 없앨 수 있음 
 * 
 *
 * */
