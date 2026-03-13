	package com.kh.first;
	
	public class OOP {
		
		public static void food() { // 가격 스탬프 메서드
			
			MyFirstClass obj1 = new MyFirstClass(); //인스턴스 생성
			MyFirstClass obj2 = new MyFirstClass(); 

			/* System.out.println(obj1.getA()); //초기값 확인 : default
			 System.out.println(obj1.getB()); //초기값 확인 : 100 */
			 	
				 // 객체1
				 obj1.setA("카스타드"); // 데이터 수정(객체) > 실제론 DB에서 받아서 틀만 채움
				 obj1.setB(1500); // 데이터 수정(객체) > 실제론 DB에서 받아서 틀만 채움
				 obj1.setC('B');
				 obj1.setD('A');
				 obj1.setE('1');
				 // 객체 2
				 obj2.setA("초코파이"); 
				 obj2.setB(900);  
				 obj2.setC('A');
				 obj2.setD('D');
				 obj2.setE('3');
				 
				 	if (obj1.getB() < 1000) { String result = "제품명 %s,  %d원 %c+ 등급 소비코드: %c%c".formatted(obj1.getA(), obj1.getB(), obj1.getC(), obj1.getD(), obj1.getE());
					            System.out.println(result);} // 소비자 등급 상향 제어 로직
					else { String result2 = "제품명 %s,  %d원 %c등급 소비코드: %c%c".formatted(obj1.getA(), obj1.getB(), obj1.getC(), obj1.getD(), obj1.getE()); 
							 	System.out.println(result2);} 
			 
				 	if (obj2.getB() < 1000) { String result = "제품명 %s,  %d원 %c+ 등급 소비코드: %c%c".formatted(obj2.getA(), obj2.getB(), obj2.getC(), obj2.getD(), obj2.getE());
				 				System.out.println(result);} // 소비자 등급 제어 로직
					else { String result2 = "제품명 %s,  %d원 %c등급 소비코드: %c%c".formatted(obj2.getA(), obj2.getB(), obj2.getC(), obj2.getD(), obj2.getE());
							 	System.out.println(result2);}
		}
		
			public static void main(String[] args) { // 메서드 호출
				food();
			}
		
	
	}
