package com.kh.chap01.run;

import com.kh.chap01.Integers;

public class Run {

	public static void main(String[] args) {
		// 전제 조건 : 정수값을 여러개 다루고 싶음
		// 몇개를 쓸지 모르겠음 그냥 많이 쓰고 싶음
		
		
		Integers i = new Integers();
		i.add(3);
		i.add(6);
		i.add(9);
		i.add(12);
	
		System.out.println(i.get(2));
		System.out.println(i.get(5));
		
		
		
	}
	
	
		

}
