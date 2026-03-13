package com.kh.first; //패키지 선언부 : 현재 클래스의 위치


public class HellowWorld {
	
	
	 public static void main(String[] args) {
		
 	String A = "Hello ";
	StringBuilder sb = new StringBuilder();
	
	sb.append(A);
	sb.append("World");
		
		System.out.println(sb);  // SB 주석은 프로그램을 동작 시키는데도 어떤 영향을 끼치지 않음.
		
									// 주석을 필히 달아 유지보수 시간을 줄일 수 있음.
		
	
		String G = "Hello ";
		StringBuffer sbf = new StringBuffer();
		
		sbf.append(G);
		sbf.append("World");
			
			System.out.println(sbf);  //SBF 
		
		
		String C = "Hello ";
		String D = "World1";
		StringBuilder sbe = new StringBuilder();
		
		sbe.append(C);
		sbe.append(D);
			
			System.out.println(sbe);
		
			
		String HW = "Hello World2"; // 행의 끝까지 모든 내용을 주석으로 간주.
								// 클래스들을 용도에 맞게 구분해서 보관하는 것을 권장
								// 패키지는 적어도 세 단계 이상으로 만들어주는 것을 권장함. ex) com.(회사이름).(플젝이름/팀이름/카테고리이름/도메인이름)
		
		System.out.println(HW); // Scope {} 중괄호는 열리고 닫히는 부분을 이야기하며, 복합문을 구성하는 요소
								// 종속된 문장이 여러 줄 일때'{'로 시작하고 '}'로 닫는다. 
								// main method : 프로그램의 시작점(Entry Point), 프로그램 당 무조건 한개는 존재해야함 * 실행을 할 주체자가 필요하기 때문.
		System.out.println("Hello World3"); 
} 
	



			public static void printMyName() {     // 메소드 선언
				System.out.print("안녕하세요 제 이름은 윤성현 입니다.");	
			}
			
			public static void main(String[] args) {
				printMyName();
				
			}
		
}
		
		
	
	


