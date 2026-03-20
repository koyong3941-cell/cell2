package com.kh.chap01.abstraction.Model.vo;

import java.time.OffsetDateTime;

/* public class	클래스 식별자 {	
 * 
 * 
 * [필드부] 접근 제한자(Accesmodifier)가 붙는다.
 * 
 * [생성자부] 객체 생성 인스턴스 	
 * 
 * [메소드부] > 짖기 앉기 > Puppy 클래스가 수행할 수 있는 행위
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * }
 */
public class Puppy {		
	
	// [필드부]
	// 접근 제한자(Accesmodifier)가 붙는다. public, protected, default, public
	// 클래스 내부에 필드를 선언할 때는 반드시 접근 제한자를 붙일 것
	
	public String name;
	public String species;
	public char gender;
	public int weight;
	public int age;
	public char vaccinatedChk;
	public OffsetDateTime vaccinatedTime = OffsetDateTime.now();
	

	public void bark() {
	//[메소드부] > 짖기 앉기 > Puppy 클래스가 수행할 수 있는 행위
		System.out.println(name + "(이)가 멍멍하고 짖습니다.");
	
	
	}
	public void sit() {
		//[메소드부] > 짖기 앉기 > Puppy 클래스가 수행할 수 있는 행위
			System.out.println(name + "(이)가 앉습니다."+ "앉기 훈련(운동)으로 "+weight+"의 몸무게로 변경되었습니다.");
		weight --;
		
		}
	
	
	
}