package kh.com;

public class Casting {

	public static void numcasting() {
		// Type Casting 자료형 변환 중요

		// *자료형을 바꾸는 개념

		// =(대입연산자)를 기준으로 왼쪽 = 오른쪽은 같은 자료형이어야 한다. (Obj를 생성 시 타입안정성 다형성 때문, 잘못된 자료로 담으면
		// 오류남)
		// 같은 자료형이 아닌데 연산을 하고 싶으면 형변환을 통해 맞춰야함.
		// 작은 크기의 자료형 > 큰 크기의 자료형 직접 형변환 필요 없음(묵시 * 강제형변환 > 자동형변환이 이루어지지 않은 경우 진행)

		/*
		 * int numInt = 1; double numDouble = 1.0;
		 * 
		 * if ( numInt > numDouble) { System.out.println(true);}
		 * 
		 * else { System.out.println(false); } // 실제 크기가 아닌 그릇의 크기로 결정됨
		 */

	}

	public static void autoCasting() {

		int numInt2 = 7;
		int numInt4 = 8;
		Double numDouble2 = 5.0;

		int numInt3 = 5;
		Double numDouble4 = 6.0;

		System.out.println((int) '2');
		System.out.println(50 == (int) '2');

		/*
		 * System.out.println(numInt2); double numDoubleChange = (double)numInt2;
		 * System.out.println(numDoubleChange);
		 * 
		 * System.out.println((double)numInt4); // 묵시적 형변환(자동형변환)
		 * System.out.println(numInt3 * numDouble4); // 산술변환(소수는 정수를 이긴다.)
		 * 
		 * int bignum = 120; long smalllong = (long)bignum;
		 * System.out.println(smalllong);
		 */

	}

	public static void main(String[] args) {

		numcasting();
		autoCasting();

	}

}
