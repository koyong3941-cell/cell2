package chapter01.condition;

import java.util.Scanner;

public class gugudan {

	// 구구단 프로그램
	// 사용자에게 정수를 입력받아서
	// 입력한 정수의 단을 출력해보기
	// 4*1 =4 입력값*입력값=결과값
	
		public void guguCalc() {
	
 Scanner sc = new Scanner(System.in);	
 
 	System.out.println("구구단 실행");

 	System.out.print("값을 입력해주세요: ");
 	
 	if(sc.hasNextInt()) {
	 	int inputNum = sc.nextInt();
	 	sc.nextLine();
	 	
	 		if(inputNum >= 1) {for(int i = 1; i <= 9; i++) // 정상 케이스 결과
	 			{int calcFinal = inputNum*i;
	 			String resultgugu = "%d X %d = %d".formatted(inputNum, i, calcFinal);
	 			System.out.println(resultgugu);
	 				}
	 						} 
	 		else {System.out.println("오류발생 * 1 이상의 숫자만 입력해주세요."); return;} // 에러 케이스 방어 로직( 0 이하의 숫자 탈락)
 							}
	 		else {String invaildText = sc.next();
	 				System.out.println("오류발생 *문자(" + invaildText + ")는 의도된 입력값이 아닙니다."); return;} // 에러 케이스 방어 로직(문자 탈락)
		}
	
}
