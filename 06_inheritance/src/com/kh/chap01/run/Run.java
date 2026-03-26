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
 * 오늘날 상속보다 합성을 통해 구현하는 것을 권장함.
 * 
 * 상속의 특징 : 
 * - 자바는 클래스 간의 다중상속을 지원하지 않음(단일 상속만 가능)
 * - 명시되진 않았지만 자바의 모든 클래스는 Object의 후손 클래스 > 모든 객체는 Object에 존재하는 멤버를 사용할 수 있음. > .Object를 통해 object 수정 가능
 * 
 *
 * */
