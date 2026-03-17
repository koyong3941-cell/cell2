package chapter01;

import java.util.Scanner;

public class Whileandif {
	
	public static void whileif() {

		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("숫자를 입력하세요: ");
		int answer = (int)(Math.random()*10+1);
		
			int input = sc.nextInt();
			sc.nextLine();

		while(answer != input) {
			sc.nextLine();
			if (answer < input) {System.out.println("새로운 번호를 입력해 주세요");}
			else if(false) {System.out.println("정답");}
			else {System.out.println("Fatal Error Occurred");}
		}
				
		
		
		
		
	}
	
	

}
