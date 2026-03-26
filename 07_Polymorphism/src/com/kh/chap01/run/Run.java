package com.kh.chap01.run;

import com.kh.chap01.model.vo.Child1;
import com.kh.chap01.model.vo.Child2;
import com.kh.chap01.model.vo.Parent;

public class Run {
	
	public static void main(String[] args) {
		// 다형성 (Polymorphism): 부모클래스 자료형으로 여러 자식 클래스를 다루는 기술
		// 다각형 + 형태 *동소체처럼 탄소지만 다이아몬드, 연필 심처럼 다른 형태
		// 상속을 이해해야 다형성을 이해할 수 있음 
		// 필드/메소드 > 안 중요함
		// ☆★☆★☆★☆★☆★☆★☆★ 부모의 타입(자료형)을 상속 받아 사용할 수 있음 ☆★☆★☆★☆★☆★☆★☆★
		
		
		Parent p1 = new Parent();
		
		p1.printParent();
		// p1.printChild(); *자식의 멤버는 부모가 쓸 수 없음
		// p1변수로는 Parent타입의 객체만 사용 가능
				
		Child1 c1 = new Child1();
		c1.printChild1();
		c1.printParent();
		
		// = 를 기준으로 양변의 자료형이 같아야한다.	
		Parent p2 = (Parent)new Child1();
		// 양쪽 자료형이 다름에도 불구하고 대입될 수 있는 이유는 부모클래스인 Parent가 자식클래스인 Child1에게 자료형을 상속해 주었기 때문에
		// Child1 객체가 Parent타입으로 형변환을 수행해서 대입됨
		p2.printParent();
		
		((Child1)p2).printChild1();
		// 부모 타입 자료형으로 자식객체를 다룰 수 있음
		
		
		// UpCasting > 묵시적 형변환 가능 자식 > 부모
		//
		// DownCasting > 명시적 변환 부모 > 자식
		// Child1 타입 객체 2, Child2 타입 객체 2
		
		// 배열 == 한 자료형의 여러 주소값을 관리할 수 있음.
		
		Child1[] ar1 = new Child1[5]; 
		Child2[] ar2 = new Child2[5];
		Parent[] arr = new Parent[5];
		
		arr	[0] = new Child1();
		arr[1] = new Child2();
		arr[2] = new Child1();
		
		for(int i = 0; i < arr.length; i++) {
			if (arr[i] instanceof Child1) { ((Child1)arr[i]).printChild1();}
		else if (arr[i] instanceof Child2) { ((Child2)arr[i]).printChild2();}
	
		// 동적바인딩 : 프로그램	"실행 전" 컴파일 시점에 정적 바인딩 수행 실질적으로 참조하는 개체가 해당 메소드를 오버라이딩 했다면 <= 전제조건
		//           프로그램 실행시점(Runtime) 동적으로 자식클래스의 오버라이딩 된 메소드를 호출
		//	
		//			 
			
			
		} 
		
		
	}

}
