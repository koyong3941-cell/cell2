package com.kh.controller;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {
	private static final int hundred = 100;
	private int num2 = 0;
	Scanner sc = new Scanner(System.in);
	// NullPointerException : 주소값이 있을거라 예상하고 객체를 참조했더니 null 값이 들어있는 경우 발생하는 예외
	// ArrayIndexOutOfBoundsException : 배열에 부적절한 인덱스로 접근 시 발생
	// ArithmeticException : 나누기 연산을 0으로 나누면 발생하는 예외
	// InputTypeMisMatchException : 입력버퍼의 값이 자료형과 일치하지 않을때	 발생하는 예외
	
	// 개발자가 예측이 가능함
	// ClassCastException : 허용할 수 없는 형변환을 진행할 경우
	
	
	// ArithmeticException : 
	public void divZero() {
		
	
		/* System.out.println("나누기 프로그램 입니다.");
		System.out.print("첫번째 정수를 입력해 주세요 : ");
		int num = sc.nextInt();
		System.out.print("두번째 정수를 입력해 주세요 : ");
		int num2 = sc.nextInt();
		
		
		//예외처리 : 예외상황을 감지하고 예외사항 발생 시 프로그램이 비정상적으로 종료가 되는 것을 방지하고 적절한 대응을 조취하는 모든 절차
		
		// 예외처리 구문
		// try ~ catch
		try {
			(num/num2) 예외가 발생할 수도 있는 구문	
		}
		catch(발생할 예외 클래스명) {해당 예외 발생 시 실행할 구문} 
		
		try {System.out.print("연산결과 : " + (num/num2));}
		
		catch(ArithmeticException e) {System.out.println("두번째 정수에 0을 입력할 수 없습니다.");}
		
		
		sc.close();
		System.out.println(" 결과 산출 계산기 종료!");  */
		
		while(true) {
			System.out.println("메뉴를 선택해주세요.");
			System.out.println("1. 추가하기");
			System.out.println("2. 삭제하기");
			System.out.println("3. 종료하기");
			System.out.print("1번 혹은 2번을 입력해주세요 : ");
			
			int menu = 0;
			try {menu = sc.nextInt();
			}
			catch(InputMismatchException e) {System.out.println("잘못된 타입을 입력하셨습니다.");}
			
		
			sc.nextLine();
			System.out.println(menu+"번을 선택하셨습니다.");
			System.out.println(" 전자 메뉴판 종료!");
			sc.close();	
		
	}
	}
	
	public void multiCatch() {
		// 사용자에게 정수값을 하나 입력 받아 100을 입력한 정수 값으로 나눈 결과 출력.
		
		
			try {
			num2 = sc.nextInt();
		System.out.println("결과 : " + (hundred/num2));}
		 catch(InputMismatchException e) {System.out.println("숫자값을 입력해주세요");}
		catch(ArithmeticException d) {System.out.println("0으로 나눌 순 없습니다.");} 
			
	}	
	
	public void orderByCatch() {
		// 배열
		// 사용자에게 정수값을 입력 받아서
		// 입력 받은 만큼의 크기를 가진 배열을 생성 및 할당하고
		// 이 배열의 100번째 인덱스에 대입되어있는 기본값을 출력
		System.out.println("정수를 입력하시오 : ");
try {
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println(arr[100]);
} catch(ArrayIndexOutOfBoundsException e)
{System.out.println("제대로 된 걸 입력해주세요");}


catch(RuntimeException e){
	e.printStackTrace();

	System.out.println("제대로 된 걸 입력해주세요");}
	finally {		sc.close();
	}
}

}
	
	
	


