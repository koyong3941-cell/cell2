package kh.com;

import java.util.Scanner;

public class Forsubject {
	
	public static void triple() {
		
	Scanner sc = new Scanner(System.in);
	String A = "1번 메뉴 그냥치킨";
	String B = "2번 메뉴 겉바속촉 치킨";
	String C = "3번 메뉴 튀킴";
	String D = "메뉴 미선택";
		
	System.out.println("깐부 치킨에 오신 것을 환영합니다. 해당 메뉴 중에서 주문해주세요.");
		
		System.out.println(A);
		System.out.println(B);
		System.out.println(C);
		System.out.println("메뉴 번호를 입력해주세요");
		
		String text = sc.next();
		sc.nextLine();
		
		String selected = text == 1 ? A
		: text == 2? B
				: text == 3? C
			:   D;
		
		
		String result = "%d번 메뉴가 선택되었습니다.".formatted(selected); 
		System.out.println(result);
		
		
		
		
		
		sc.close();
		
		
		
		
		
		
		
		
		
		
	}
	
	

			
	
	
	
	

}
