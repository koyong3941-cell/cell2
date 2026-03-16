package kh.com.constant;

import java.util.Scanner;


public class Operator {

/* public static int numB = 1;
	
	
public static void forOperator() {	
	
	
	for(int i = 0; i<25; i++) {		
		System.out.println(numB++);
	}
}

public static void main(String[] args) {
	forOperator();
	
} */
public static void Test() {
	

	
// 1. 사용자에게 1개의 정수값을 입력 받음
// 2. 입력한 정수 값이 0보다 크면서 짝수인지 연산
	

	/* Scanner sc = new Scanner(System.in);
	
	//1.
	System.out.print("정수값을 입력해 주세요.: ");
	
	int number = sc.nextInt();
	sc.nextLine();
	
	System.out.print("정수값을 입력해 주세요: ");
	
	int number2 = sc.nextInt();
			
	System.out.println(number==number2);
	
	System.out.println("다음 문제");

	
	//2.
	System.out.print("정수값을 입력해 주세요.: ");
	
	int number3 = sc.nextInt();
	sc.nextLine();
	
	System.out.println(number3>=0 && number3%2==0); 
	
	System.out.println("다음 문제");
	
	//3. 
	// 사용자에게 정수값을 입력 받아서
	// 입력 받은 정수값을 변수에 대입한 뒤
	// 콘솔창에 출력해보세요
	System.out.print("정수값을 입력하세요... : ");
	
	int number4 = 5; 
	int number5 = sc.nextInt();
	sc.nextLine();
	
	System.out.println(number4  == number5); 
	
	
	sc.close(); */
	
}

	public static void orOperator() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("값을 입력 하세요>");
		
		char ch1 = sc.nextLine().charAt(0);
		
		System.out.print("사용자가 입력한 값이 A인지 \n");

		System.out.print(ch1=='A');
		
	}

public static void main(String[] args) {
	Test();
	orOperator();
	
	
}

}