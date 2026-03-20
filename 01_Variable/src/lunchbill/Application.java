package lunchbill;
		
import java.util.Scanner;
		
public class Application {
		
		public static FindLunchMenu inputMark(){
					
				Scanner sc = new Scanner(System.in);
					
			    FindLunchMenu  keyObj = new FindLunchMenu();

			    	System.out.print("원하시는 메뉴를 입력해주세요: ");
			        
				        String text = sc.next();
				        sc.nextLine();
				        
				    System.out.print("주문을 원하시는 개수를 입력해주세요: "); 
				        
				    	int text2 = sc.nextInt();
				    	sc.nextLine();
				        		
							keyObj.setInPutValue(text);	
							keyObj.setFoodOrderCount(text2);
			
			        System.out.println("입력하신 맥도날드 메뉴: " + text + " 주문 개수: " + text2);
			        	return keyObj;
				}
				
			public static void stringTyper(FindLunchMenu m1){
				
				m1.setFood(m1.getInPutValue()); // Initialize object and set data
				m1.setFoodP(7990);
				m1.setPersonC(m1.getFoodOrderCount());
				
				if (m1.getFinalCalc() >= 40000) {
						String resultTck1 =  "%s 주문 완료(VAT 포함)\n-----------------------------\n고객님의 주문 총금액은 %,.0f원입니다. *40,000원 이상 추가 구매 고객이시므로 프로모션 할인이 제공됩니다.\n구매 시간: %s"
						.formatted(m1.getFood(),m1.getFinalCalc(),m1.getorderTime());
				System.out.println(resultTck1);}
				
				else {String resultTck2 =  "%s 주문 완료(VAT 포함)\n-----------------------------\n고객님의 주문 총금액은 %,.0f원입니다.*40,000원 이상 구매 시 프로모션 할인 제공.\n구매 시간: %s"
						.formatted(m1.getFood(),m1.getFinalCalc(),m1.getorderTime());
				
				System.out.println(resultTck2);}
				}
				
				public static void main(String[] args){ 

					FindLunchMenu m1 = inputMark(); 
					stringTyper(m1); // entry point for exhibit Execution
				
				}
					
	
		}
