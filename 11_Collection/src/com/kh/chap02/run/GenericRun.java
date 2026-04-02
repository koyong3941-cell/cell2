package com.kh.chap02.run;

import java.util.ArrayList;
import java.util.List;

import com.kh.chap02.model.Box;
import com.kh.chap02.model.vo.Plant;


public class GenericRun {

	public static void main(String[] args) {

		
		/* List<String> list = new ArrayList();
		list.add("test");
	
		// 꺼낼때 불편함
		
		System.out.println(list.get(0)); // 형 변환할 필요가 없음, 컴파일 시점에서 체크 */
		
		/* StringBox sb = new StringBox();
		IntegerBox ib = new IntegerBox();
		
		sb.set("test");
		ib.set(3); */
		
	
		
		Box<String> sb = new Box();
		
		sb.setItem("dd");
		
		System.out.println(sb.getItem());
		
		
		Box<Integer> ib = new Box();
		
		ib.setItem(123);
		
		System.out.println(ib.getItem());
		

		// 요소(Element)로 사용 시 E로 기입
		// 타입(Type)로 사용 시 T로 기입(아무거나 괜찮음)
		// 키(key)로 사용 시 K로 기입(Map)
		// 값(Value)으로 사용 시 V
		// 숫자타입(number)로 사용 시 N 기입
		// 반환타입 사용 시 R 기입
		
		
		List<Plant> plants = new ArrayList();
		plants.add(new Plant("식물","관엽"));

		
		System.out.println(plants);
		// 1. 다룰 요소의 타입을 제한할 수 있음 > 실수를 줄일 수 있음
		// 2. 매 번 형변환하는 절차를 없앨 수 있음 > 코드 작성할때 편함
		
		
		
		
		
		
		

	}

}
