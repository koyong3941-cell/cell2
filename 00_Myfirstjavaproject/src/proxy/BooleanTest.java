package proxy;

public class BooleanTest {
	
	public static void booleanTestMethod(){
		
		int intNum = 15;
		short shortNum = 5;
		long longNum = 1500L;
		float floatNum = 1.5F;
		double doubleNum = Math.round(14000.55);

	boolean isTrue;
	isTrue = true;
	System.out.println(isTrue);
	isTrue = false;
	System.out.println(isTrue);
	
	
	System.out.println(intNum + shortNum); // 일반 계산
	
	System.out.println(longNum * floatNum); // 묵시적 변환
	
	System.out.println((int)doubleNum + (int)floatNum); // 명시적 변환
	
	System.out.printf("논리자료형 %b, 정수자료형 %d", isTrue ,intNum);
	
	String result = "\n논리자료형 %b, 소수자료형 %,2f" .formatted(isTrue, doubleNum);
	
	System.out.println(result);
	
	double result2 = Math.floor(doubleNum);
	
	System.out.println(result2);
	
	}
	
	public static void main(String[] args) {
		
	
		
		
		booleanTestMethod();
		
	}
}
