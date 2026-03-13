package lunchbill;

public class Application {
	public static void stringTyper(){
		FindLunchMenu m1 = new FindLunchMenu();

		
		m1.setFood("트리플치즈버거세트"); //Initialize object and set data
		m1.setFoodP(7990);
		m1.setPersonC(5);
	
		
		
		if (m1.getFinalCalc() >= 40000) {
				String resultTck1 =  "%s 주문 완료(VAT 포함)\n-----------------------------\n고객님의 주문 총금액은 %,.0f원입니다. *40,000원 이상 추가 구매 고객이시므로 프로모션 할인이 제공됩니다.\n구매 시간: %s"
				.formatted(m1.getFood(),m1.getFinalCalc(),m1.getorderTime());
		System.out.println(resultTck1);}
		
		else {String resultTck2 =  "%s 주문 완료(VAT 포함)\n-----------------------------\n고객님의 주문 총금액은 %,.0f원입니다.*40,000원 이상 구매 시 프로모션 할인 제공.\n구매 시간: %s"
				.formatted(m1.getFood(),m1.getFinalCalc(),m1.getorderTime());
		
		System.out.println(resultTck2);}
		}
		
		public static void main(String[] args) { 
			stringTyper(); //entry point for exhibit Execution
		}
			
		
	
}
