package chapter01.condition;

public class LoopFor {
	public void methodfor() {
		/*	
		// 괄호 안 은 횟수를 지정하는 역할
		// 초기식; 조건식; 증감식 세 가지 요소로 구성됨
		//	for(초기식; 조건식; 증감식 ){ 반복하고자 하는 코드}
		
		- 초기식 : 반복문을 시작할 때 " 초기에 단 한번 만 실행"될 구문
			반복을 할때 필요한 변수를 선언하고 초기화 하는 구문(제어변수) => int i=0;
		- 조건식 : "반복문이 실행될 조건"을 작성하는 구문 
				  조건식의 결과가 true일 경우 반복문을 수행
				  조건식의 결과가 false일 경우 반복문을 멈추고 for문 블럭을 빠져나옴 => i<5;
		- 증감식 : "반복문을 제어하는 변수에 대입된 값"을 증감하는 구문 
				  꼭 그래야 하는 것은 아니지만 보통 초기식에서 선언된 변수를 가지고 증감식 작성	
				  이때, 보편적으로 증감연산자를 사용
*/		

		int i;
		for(i = 1; i <= 10; i++) {
		/* System.out.println("테스트"+ (i) + "회"); */
			 }
			System.out.println(i - 1 + "회 반복 완료");	
	}
		int height = 5;
		public void drawinTriangle() {
			for(int i2 = 1; i2 <=height; i2 ++) {System.out.println(' '); // 공백
				for(int i3 =1; i3 <= (height-1); i3++) {System.out.println('*');} // 별
			}
			
			
			
			
		}
	
	
	// 제어 변수는 보통 i, j, k > COBOL
	

}
