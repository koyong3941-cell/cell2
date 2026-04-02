package com.kh.run;

public class WrapperRun {
	public static void main(String[] args) {
		// Wrapper Class	
		// 기본 자료형을 참조자료형으로 포장해주는 클래스를 Wrapper Class라고 함.
		// 기본 자료형(int, boolean) > UpperCase로 표현됨 Boolean, Byte 등
		// Wrapper Class 기본 자료형을 객체로 취급해야 하는 경우 씀
		// 메개변수 자료형이 기본 자료형을 못 받는 경우
		// --------이론적으로 하는 이야기
		// 실무에선 만약 조회를 검증한다고 하면 0일 경우 조회가 불가능해서 0인지 아닌지 알 수가 없음, Wrapper Class로 null처리를 할 경우 명확하게 알 수 있기 때문에 씀
		
		
		
		
		
		int num1 = 0;
		int num2 = 25;
		

		
		Integer i1 = num1;
		Integer i2 = num2;
		System.out.println(num1+num2);
		System.out.println(i1.equals(i2));
		System.out.println(i1.compareTo(i2)); // a가 b보다 크면  1 반환, a가 b보다 작으면 -1 반환, 같으면 0 반환
		
		
		String str1 = "1";
		String str2 = "1.5";
		// 파싱 (Parsing) == 특정 데이트 규칙에 따라서 분석하고 해석하는 과정
		Double.parseDouble(str1);
		Double.parseDouble(str2);
		System.out.println(str2+str1); //아주 좋다	
		
		
		
		
		
		
		
		
		
	}
}
