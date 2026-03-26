package com.kh.chap03.run;

import com.kh.chap03.model.vo.KakaoWebtoon;
import com.kh.chap03.model.vo.NateWebtoon;
import com.kh.chap03.model.vo.NaverWebtoon;
import com.kh.chap03.model.vo.Webtoon;

public class Run {
	
	public static void main(String[] args) {
		
		
		Webtoon  wbToon = new Webtoon("광마회귀","JP","금요일");
		NaverWebtoon nvWbToon = new NaverWebtoon("펜홀더", "이은재","수요일", "쿠키");
		KakaoWebtoon kkWbToon = new KakaoWebtoon("70", "김재희","휴재", true);
		NateWebtoon ntWbToon = new NateWebtoon("아무개", "작가");	
		
		
		System.out.println(wbToon.info());
		System.out.println(nvWbToon.info());
		System.out.println(kkWbToon.info());
		System.out.println(ntWbToon.toString());
		// toString(): 해당 객체의 Fullclass(패지지명.클래스)+ heap 주소값을 16진수 형태로 반환 
		// * 모든 클래스는 Object 클래스를 상속 받기 때문에 모든 클래스는 toString()을 상속 받을 수 있음
		
	}

}
