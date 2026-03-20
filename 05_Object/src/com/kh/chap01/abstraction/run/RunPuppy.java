package com.kh.chap01.abstraction.run;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import com.kh.chap01.abstraction.Model.vo.Puppy;
import com.kh.chap01.abstraction.view.PuppyCare;

public class RunPuppy {
	
	public static void main(String[] args) {
		

		
		// 현실세계 강아지 > 자바 세상의 객체로 구현
		// 종: 푸들, 이름 : 나폴레옹, 나이 : 5, 몸무게 : 8Kg 성별 : F, 접종 여부 : O
		// 강아지 객체 생성해보기
		
		
			Puppy josh = new Puppy();
			Puppy khan = new Puppy();
			PuppyCare kane = new PuppyCare();
			
		
		// new 라는 예약어 사용 (객체생성 인스턴스화)	
		// 메모리 heap 영역에 데이터를 올림.
	
		josh.name = "조쉬";
		josh.species = "시츄";
		josh.age = 5;
		josh.weight = 8;	
		josh.gender = 'F';
		josh.vaccinatedChk = 'Y';
		josh.vaccinatedTime= OffsetDateTime.now();;
		
		khan.name = "칸";
		khan.weight = 9;
		
		// 개발자가 직접 강아지 자료형을 만듦 > 클래스를 통해
		// 클래스란 객체들의 정보(속성, 행위)들을 남아내는 그릇 또는 틀 또는 설계도 또는 명세
		// 소프트웨어 == 물리적 실체가 없음
		// 객체지향 프로그래밍	현실 세계의 개체의 속성과 행위를 가진 것을 객체로 생성하여 객체 간의 관계를 맺고 상호작용을 통해 프로그래밍을 하는 개발방법론(Development Methodology)	
		
	
		/* System.out.println("이름: " + josh.name +" 종 :"+ josh.species+  " 예방접종 날짜: "+ josh.vaccinatedTime); */
		// josh.bark();
		// khan.bark();
		// khan.sit();
		kane.runnin();
	
	
	
	}
	
	
	
	

}
