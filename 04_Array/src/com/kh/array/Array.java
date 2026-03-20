package com.kh.array;

import java.util.Arrays;
import java.util.Scanner;

public class Array {
	
	/*
	// 변수(Variable)
	// 메모리(RAM) 공간에서 DATA(VALUE)값을 저장하는 공간
	
	// 변수의 특징
	 * 자료형이 정해져 있다
	 * 고유한 식별자가 필요하다
	 * 선언된 Scope 에서만 사용 가능하다, 하나의 변수 공간에는 하나의 값만 대입될 수 있다.
	
	// 배열(Array) : 자료구조, 하나의 배열에 여러가지 값을 담을 수 있음.
	 * 단, "같은 자료형의 값들" 만 담을 수 있음.	
	 * 동종 모음(homogeneous collection)이라고도 부름.
	 * 배열은 논리구조와 논리구조가 동일한 특징(구조가 메모리에 순차적으로 저장됨)
	 * > 배열에 각 공간에 접근할 때 사용하는 개념 index * index는 0부터 시작한다.
	*/
public void method1() {
	// 다섯개의 정수를 변수에 대입한 뒤 정수값을 모두 더한 값을 출력
	/*
	int num1 = 15;
	int num2 = 19;
	int num3 = 22;
	int num4 = 88;
	int num5 = 9;
	System.out.println(num1 + num2 + num3 + num4 + num5); */
	// 배열
	// 1. 배열 선언
	// String list[]; 자료형, 배열명[];
	// String[] list; 자료형[], 배열명; 보편적으로 2번째 방법을 선호
	
	// 2. 배열 할당
	// 배열에 몇개의 값이 들어갈 것인지 크기를 정해주는 과정.
	// [표현법]
	// int[] nums; // 선언
	// nums = new int[5]; // 할당
	// int[] arr = new int[5]; // 선언과 동시에 할당
	// 배열은 참조자료형이다.
	
	// 기본 자료형 : boolean, int, char > 변수 공간에 실제 값을 바로 담을 수 있음.
	// 참조 자료형 : int[], char[]... > 변수 공간에 주소값을 담을 수 있음 
	
	Scanner sc = new Scanner(System.in);
	 /*//epoch time으로 랜덤화 및 뽑기
		long epochTime = System.currentTimeMillis(); // 에폭 타임
		String valChk = String.valueOf(epochTime); // String으로 변경 
		int numFstChk = Character.getNumericValue(valChk.charAt(11)); // charAt 메서드 이용 String화된 문자 추출 및 다시 숫자화(첫번째 접두사 생성)
		int numSecChk = Character.getNumericValue(valChk.charAt(12)); // charAt 메서드 이용 String화된 문자 추출 및 다시 숫자화(둘째 접두사 생성)
		
		long epochTime = System.currentTimeMillis(); // 에폭 타임
		String valChk = String.valueOf(epochTime); // String으로 변경 
		int numFstChk = Character.getNumericValue(valChk.charAt(11)); // charAt 메서드 이용 String화된 문자 추출 및 다시 숫자화(첫번째 접두사 생성)
		int numSecChk = Character.getNumericValue(valChk.charAt(12)); // charAt 메서드 이용 String화된 문자 추출 및 다시 숫자화(둘째 접두사 생성)
	
		System.out.println("당신의 동물을 뽑아드립니다.");
		System.out.println("아무키를 입력하세요");

		String[] stArFst = new String[10]; // new > heap 영역에 저장
		stArFst[0] = "정신나간";
		stArFst[1] = "용감한";
		stArFst[2] = "무서운";
		stArFst[3] = "행복한";
		stArFst[4] = "건방진";
		stArFst[5] = "재빠른";
		stArFst[6] = "게으른";
		stArFst[7] = "신난";
		stArFst[8] = "시건방진";
		stArFst[9] = "괘씸한";
			
		String[] stArSec = new String[10];
		stArSec[0] = "원숭이";
		stArSec[1] = "강아지";
		stArSec[2] = "황소";
		stArSec[3] = "개구리";
		stArSec[4] = "쥐";
		stArSec[5] = "물범";
		stArSec[6] = "햄스터";
		stArSec[7] = "듀공";
		stArSec[8] = "돌고래";
		stArSec[9] = "기린";
	
		System.out.println(stArFst[numFstChk] + " " +stArSec[numSecChk]); */
		
	
		//Math.random으로 랜덤화 및 동물 성격 뽑기	
		int randomNumGenerator = (int)(Math.random()*10);
		System.out.println("당신의 동물을 뽑아드립니다.\n아무키를 입력하세요 : ");
		sc.nextLine();
		
		String[] stArFst = new String[10]; // new > heap 영역에 저장
		stArFst[0] = "정신나간";
		stArFst[1] = "용감한";
		stArFst[2] = "무서운";
		stArFst[3] = "행복한";
		stArFst[4] = "건방진";
		stArFst[5] = "재빠른";
		stArFst[6] = "게으른";
		stArFst[7] = "신난";
		stArFst[8] = "시건방진";
		stArFst[9] = "괘씸한";
			
		String[] stArSec = new String[10];
		stArSec[0] = "원숭이";
		stArSec[1] = "강아지";
		stArSec[2] = "황소";
		stArSec[3] = "개구리";
		stArSec[4] = "쥐";
		stArSec[5] = "물범";
		stArSec[6] = "햄스터";
		stArSec[7] = "듀공";
		stArSec[8] = "돌고래";
		stArSec[9] = "기린";
		
		System.out.println(stArFst[randomNumGenerator]+ " " +stArSec[randomNumGenerator]);
}
		public void method2() {
		
			
									// 배열 언제 씀? > 사용해야하는 값과 개수가	명확한 경우에만 사
									// 임시 비밀번호 발급, 인증코드 발급
									// 배열을 직접적으로 사용하는 빈도는 적으나 자바에서는 항상 배열을 사용하고 있음.
									//연결이 끊긴 기존의 배열은 일정시간이 지나면 GC를 알아서 삭제 *자동 메모리 관리(양날의 검)
									//기존배열식별자에 할당만 새롭게 한다면 > 기존 참조하고 있던 연결이 끊기고 새로운 배열 가르킴
									//char 형 배열 들어갈 수 있는 값, : 주소값 들어갈 수 있는 타입 : char형 배열 타입
									//char형 기본 값 '', 정수형의 기본값 = 0, 실수형의 기본값 = 0.0
			
			int[] arr = {100, 200, 300};
			System.out.println(Arrays.toString(arr)	);
			System.out.println(arr[2]);
			
}
			// *배열 복사
			//  1. 얕은 복사★ : 변수/자료형 이후 가장 중요한 내용 >주소값에 대입하는 대상이 같다.
			//  2. 깊은 복사 : 보통 기존 배열의 크기보다 큰 배열로 복사하는 경우가 많음.
			
			public void method3() {
		//  1. 얕은 복사★	
			int[] origin = {1,2,3};
			int[] copy = origin;
			System.out.println(Arrays.toString(copy));
				
			origin[2] = 33;
				
			System.out.println(Arrays.toString(origin));
			System.out.println(Arrays.toString(copy));	
			System.out.println(origin);
			System.out.println(copy);
			copy[1] = 15;
			System.out.println(Arrays.toString(copy));	
			// 얕은 복사 >주소값에 대입하는 대상이 같다.
			}
			public void method4() {
		//  2. 깊은 복사★		
			int[] origin  = {1,2,3};
			int[] copy2	= new int[10];
			

			System.arraycopy(origin, 0,copy2, 0,3);	
			System.out.println(Arrays.toString(copy2));	
			// arraycopy(원본배열, 원본에서 복사시작한 클래스, 카피배열명, 카피배열에서 복사될 인덱스, 복사요소)
			int[] copy3 = Arrays.copyOf(origin, 15);
			System.out.println(Arrays.toString(copy3));
			
			int[] copy4 = origin.clone();
			System.out.println(Arrays.toString(copy4));
			



			}	
}
