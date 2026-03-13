package kh.com.constant;

public class Constant {
	
	public static void main(String[] args){
	
		double doubleNum = 7.7;
		int integerNum = 5;
		
		
	// git 1
	
	System.out.println((int)doubleNum); // 명시적 변환
	
	System.out.println((double)integerNum * (int)doubleNum); // 묵시적 변환 소수가 정수를 이긴다.
	
		booleanTest();
	
}
	
	public static void booleanTest(){
		int booleanT1 = 8;
		int booleanT2 = 7;
			if (booleanT1 > booleanT2) {
				System.out.println(true);}
			else{ System.out.println(false);}
		
	}
	
	
	
	
}