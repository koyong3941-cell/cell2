package com.kh.controller;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class StringController {
	// String 클래스 > 불변(변하지 않음을 의미)
	public void method1() {
			// String abc = "abc";
		// "S"tring = 클래스
		String str = new String ("hello");
		String str2 = new String ("hello"); //* toString() obj의 상속을받아 오버라이드 처리되어있기 때문
		
		
		
		
		System.out.println(str);
		System.out.println(str2);
		// 2. 문자열 값을 비교하도록 오버라이딩됨
		
		
		System.out.println(str.hashCode());
		System.out.println(str2.hashCode());
		//3. hashCode()  주소값을 해싱하는 것이 아니라 실제 문자열이 담긴 값을 기반으로 해싱을 돌리도록 오버라이딩
		
		System.out.println(System.identityHashCode(str));
		System.out.println(System.identityHashCode(str2));
		
		System.out.println(str == str2);
		
		
		
		
		
		
		
	}
	
	public void method2() {
		String str = "hello?";
		String str2 = "hello?";
		
		System.out.println(str);
		System.out.println(str2);	
		
		System.out.println(str.hashCode());
		System.out.println(str2.hashCode());
		
		System.out.println("m2"+str.equals(str2));
	}
	

	public void method3() {
		String str = new String("hello?"); // heap
		String str2 = "hello?";	// heap String 형은 다른 자료형과 다르게(stack) 모두 heap이지만, 상수풀 중 하나인(Stringpool)에 올림(메모리 최적화를 위해 같은 값 존재를 검증 후
		// 변수 대입)
		
		System.out.println(str);
		System.out.println(str2);	
		
		
		str2 += "dude"; // 고로 상수풀에 이러한 작업(문자열 + 문자열)을 하면 heap 영역에서 hello 와 dude는 버려지므로 for 문으로 돌린다면 메모리와 gc에 부하를 줌.
		System.out.println(str2);
		
	}

	public void method4() {
		StringBuffer sb = new StringBuffer();

		sb.append("Hello");
		sb.append("_World");
System.out.println(sb);		
		
StringBuilder sr = new StringBuilder();

sr.append("String");
sr.append("Builder");
System.out.println(sr);
		// 동시제어 기능(Thread - safe) > 충돌나겠다! 가 아니면 굳이 구현할 필요가 없음	
		
		
	}

public void method5() {
	String str1 = "There aint got silver bullet";
	
	// 1. 문자열.length() *문자열의 길이를 반환
	
	// 2. charAt() : char
	
	
	// 3. 문자열.substring(int beginindex): string;
	
	String phoneNumber = "11054465353";
	System.out.println(phoneNumber.substring(2) );
	
	String[] emails = {"hongkong@naver.com", "newyork@naver.com","bagdad@naver.com", "busan@naver.com"};
	
	for
	(int i =0; i<emails.length; i++) {
		System.out.println(emails[i].substring(0,emails[i].indexOf("@"))	);	
	}
	
	String[] files = {"ez.jpg", "fork.jpeg","dam.com", "fu.naver"};
	
	for(int i=0; i<files.length; i++) {
		System.out.println(files[i].substring(0,files[i].lastIndexOf(".")));
	}
	
	String replaceStr = "KH 아카데미";
	System.out.println(replaceStr.replace("KH", "더조은")); // ( 바꿀 문자, 치환할 문자 )
	
	String StrUpper = "kh 아카데미";
	System.out.println(StrUpper.toUpperCase());
	
	String StrLower = "abcdefg";
	System.out.println(StrLower.toLowerCase());
	
	
	
	String randStr = "갈비, 갈비찜, 곽만근 얼큰 갈비탕";
	String[] galbi = randStr.split(",");
	
	System.out.println(Arrays.toString(galbi));
	String randStr2 = "21, 44, 54, 65"	;
	
	StringTokenizer token = new StringTokenizer(randStr, ",");
	System.out.println(token.nextToken());
	System.out.println(token.nextToken());
	System.out.println(token.nextToken());
	System.out.println(token.nextToken());
	System.out.println(token.nextToken());
	
	
	while(token.hasMoreTokens()){
	
		System.out.println(token.nextToken());

	}
}





}

	

