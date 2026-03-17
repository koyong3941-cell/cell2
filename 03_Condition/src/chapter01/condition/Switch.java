package chapter01.condition;

import java.util.Scanner;

public class Switch {
	public static void switchstart() {
		
		Scanner sc = new Scanner(System.in);
		String resultElevatorControl = "";
		
		System.out.println("층수를 입력하세요 : ");
		
		String floor = sc.next();
		sc.nextLine();
		
			switch(floor) {
			case "B1", "b1" -> resultElevatorControl = "지하 1층입니다, 문이 열립니다";
			case "B2", "b2" -> resultElevatorControl = "지하 2층입니다, 문이 열립니다";
			case "B3", "b3" -> resultElevatorControl = "지하 3층입니다, 문이 열립니다";
			default -> resultElevatorControl = "치명적 오류 발생, 승강기 자폭 프로토콜 실행 천천히 대피해주세요 :) 5, 4, 3.."; 
			}	
		
			System.out.println(resultElevatorControl);
		
		sc.close();
		return;
	}
	
		/* 개선 전 코드(: > ->) 
		 
		switch(floor) {
		case "B1" : 
		case "b1" :
			System.out.println("지하 1층입니다, 문이 열립니다.");
			break;
		case "B2" : 
		case "b2" :  System.out.println("지하 1층입니다, 문이 열립니다.");
		break;
		case "B3" : 
		case "b3" : System.out.println("지하 1층입니다, 문이 열립니다.");
		break;
		default : System.out.println("참조 범위 밖의 값입니다."); */
		
	}
