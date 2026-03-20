package com.kh.chap02.encapsulation.model.vo;
	
public class ForAlias {
long epochTime = System.currentTimeMillis(); // 에폭 타임(13자리 랜덤 숫자 호출)
private static final String welcomeMessage = "동물 별명 생성을 위해 아무키를 입력해주세요: ";
private String message;

public String getMessage() {
	final String[] traitFst = {"정신나간", "용감한", "무서운", "행복한", "건방진", "재빠른", "게으른", "신난", "시건방진", "괘씸한"};
	final String[] traitSec = {"원숭이", "강아지", "황소", "개구리", "래트", "물범", "햄스터", "듀공", "돌고래", "기린"};
	this.message = traitFst[((int)(epochTime%100)/10)] + " " + traitSec[((int)(epochTime % 10))];
		return message;
	}
	public String getWelcomeMessage() {
		return welcomeMessage;
	}

	
	
	
	

	
}
