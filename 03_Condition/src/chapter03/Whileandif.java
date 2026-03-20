package chapter03;

import java.util.Scanner;

public class Whileandif {
		
	public void method2() {
		// 1~10까지 합계 출력
		// 1부터 시작해서 1~10사이의 임의의 정수까지를 모두 더한 합계를 출력
		// random 
		
		int num1 = (int)(Math.random()*45)+1;
		int num2 = (int)(Math.random()*45)+1;
		int num3 = (int)(Math.random()*45)+1;
		int num4 = (int)(Math.random()*45)+1;
		int num5 = (int)(Math.random()*45)+1;
		int num6 = (int)(Math.random()*45)+1;
			System.out.printf("오늘의 운세 ※ 당신의 오행 행운번호 : %d, %d, %d, %d, %d, %d",num1, num2, num3, num4, num5, num6);
		
		
		
		
		
	}
				
		
		
		/*
		while문
		[표현법]
		초기식; // 필수는 아님
		while(조건식){
			반복하고자 하는 코드;
		증감식; // 필수는 아님
		
		 while문의 조건식의 결과값이 true일 경우 반복적으로 실행하고자 하는 코드를 실행;
		 
		 for > 개발자가 반복을 몇번 해야할 지 알고있다
		 while > 개발자가 반복을 몇번 해야할 지 모르고 있다
		 
		 *무한반복하는 용도로 사용할 예정
		
		public void whileif() {		
		Scanner sc = new Scanner(System.in);
		
		int i = 0; //초기식
				while(i < 3) { //조건식	
					
					i++; //증감식
					System.out.println(i);
				}
	}
		
		
		*/
		
	
	
	

}
