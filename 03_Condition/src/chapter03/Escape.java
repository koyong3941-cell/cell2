package chapter03;

import java.util.Scanner;

public class Escape {
	
	
/*	// 주의사항 : switch문 내부에 작성하는 break;문과는 구분을 해야함!
				switch문 내부에 있는 break는 switch문을 빠져나가는 용도
				
		break : break문을 만나는 순간 "가장 가까운 반복문"을 빠져나감.
				break;문이 속해 있는 반복문 "한 겹"을 빠져나감
				
*/
	public void method01(){
		// 무한반복 돌리면서
		// 매번 사용자에게 문자열을 입력 받은 후
		// 해당 문자열의 길이를 출력
		// 단, 사용자가 입력한 문자열 "exit"과 같다면 반복 종료
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {System.out.println("글자 수 체크(종료하고 싶으면'exit'를 입력하세요)");
			String keyword = sc.nextLine();
			System.out.println(keyword + "은(는)" + keyword.length()+"글자입니다!");
			
			if(keyword.equals("exit")) { break;	
			}		
}
		System.out.println("done");
		
		/*	continue : 반복문 안에서 사용하는 문법
		 * 반복문 안에서 continue를 만나면 	이후에 모든 코드를 pass
		 * 반복문 최상단 scope로 이동
		 * 
		 */
			
	}
	
	public void checkId(){
		
		System.out.println("회원가입 서비스입니다");
			Scanner sc = new Scanner(System.in);
			
			while(true) {
				System.out.println("ID를 입력해 주세요.(10글자 이하): ");
				String userId = sc.nextLine();
				
				if(userId.length()<=10) {System.out.println("ID의 길이를 10글자 이하로 제한해 주세요."); continue;}
				else {System.out.println("ID check"); }
					
					
			}
				
				
				
			}
		
		
	
}


