	package chapter01;
	
	import java.util.Scanner;
	
	public class Conditionif {
		
		public static int customerAge;	
		
		public void ifsubject(){
		
		/* (단일) if 문
		 *  [표현법] if(조건식) { 리턴 값 : 조건값이 true일 경우 braces 안의 코드가 수행됨 }
			
			/* 1. 🎟️ 놀이공원 입장료 계산기 (중첩 if문 + 복합 조건)
			가장 클래식하지만 배울 게 많은 주제입니다.
			조건 1: 나이가 13세 미만이나 65세 이상이면 '우대 요금'.
			조건 2: 하지만 '국가유공자' 증표가 있다면 나이 상관없이 무료.
			학습 포인트: &&와 ||를 섞어서 복합적인 조건을 만드는 연습. */
			
			Scanner sc = new Scanner(System.in);
			int CUSTOMERAGE_SENIOR = 65; // Discount Threshold
			int CUSTOMERAGE_JUNIOR = 10;
			int CUSTOMERAGE_JUVENILE_MAX = 19;
			int CUSTOMERAGE_JUVENILE_MIN = 11;
			int ENTRY_FEE = 6000;
			int SENIOR_DISCOUNT = 4000;
			int JUVENILE_DISCOUNT = 3000;
			int senior_Discount_Calc = ENTRY_FEE - SENIOR_DISCOUNT;
			int juvenile_Discount_calc = ENTRY_FEE - JUVENILE_DISCOUNT;	
			int Veterancy_CALC = 0; // 	 Discount Threshold
			String entryMesscustomerAge = "기본 입장료 :%,d원 // 귀하의 나이(연세)를 입력해 주세요. : ".formatted(ENTRY_FEE);
			String veterancyCheckMesscustomerAge = "국가유공자 일 경우 해당 부분에 체크해주세요(O/X) : ";
			String veterancyCheckVailed = "국가유공자입니다. 무료(%,d 원)로 입장이 가능합니다.".formatted(Veterancy_CALC);
			String veterancyCheckInvaild = "국가 유공자가 아닌 "; // Unused Message 
			String resultNormal = "당신은 일반 고객(성인	)입니다, 입장 금액 : %,d".formatted(ENTRY_FEE);
			String resultSeniorDiscount = "우대요금 연장자이므로 할인(%,d 원)이 적용됩니다. 입장 금액 : %,d원 ".formatted(SENIOR_DISCOUNT, senior_Discount_Calc);
			String resultJuvenileDiscount = "학생이므로 할인(%,d 원)이 적용됩니다. 입장 금액 : %,d원 ".formatted(JUVENILE_DISCOUNT, juvenile_Discount_calc);
			String resultJuniorDiscount = "어린이 및 유아는 무료로 입장이 가능합니다.";
			String resultFatalError = "유효한 값을 입력해 주세요.";
			String welcomeMesscustomerAge = " 방문을 환영합니다.";
					
			System.out.print(veterancyCheckMesscustomerAge);
			    char veterancy = sc.next().charAt(0);
				sc.nextLine();
				if(veterancy == 'O' || veterancy == 'o') {System.out.print(veterancyCheckVailed+welcomeMesscustomerAge);}
				else if(veterancy == 'X'|| veterancy == 'x') {System.out.println(entryMesscustomerAge);} 
				else {System.out.println(resultFatalError); return;} // Validity Check Logic

			    if(sc.hasNextInt()) {
				    customerAge = sc.nextInt();
				    sc.nextLine();
					    if(customerAge >= CUSTOMERAGE_SENIOR) {System.out.print(resultSeniorDiscount);} 
					    else if(customerAge <= CUSTOMERAGE_JUNIOR){System.out.print(resultJuniorDiscount);}
					    else if(customerAge <= CUSTOMERAGE_JUVENILE_MAX && customerAge >= CUSTOMERAGE_JUVENILE_MIN){System.out.print(resultJuvenileDiscount);}
					    else{System.out.print(resultNormal);}
					    }
					    else{System.out.print(resultFatalError); return;} // Validity Check Logic

		    System.out.print(welcomeMesscustomerAge); 
		
		    sc.close();

	
	}
	}
	
	
	/* 레거시 코드 Scanner sc = new Scanner(System.in);

	int customerAge_SENIOR = 65; // Discount Threshold
	int ENTRY_FEE = 6000;
	int SENIOR_DISCOUNT = 4000;
	int senior_discount_calc = ENTRY_FEE - SENIOR_DISCOUNT;
	int Veterancy_CALC = 0; // veterancy Discount Threshold
	String entryMesscustomerAge = "기본 입장료 :%d // 귀하의 나이(연세)를 입력해 주세요. : ".formatted(ENTRY_FEE);
	String veterancyCheckMesscustomerAge = " 국가유공자 일 경우 해당 부분에 체크해주세요(O/X) : ";
	String veterancyCheckVailed = "당신은 국가유공자입니다. 무료(%d 원)로 입장이 가능하십니다.".formatted(Veterancy_CALC);
	String veterancyCheckInvaild = "국가 유공자가 아닌 ";
	String resultNormal = "당신은 일반 고객입니다, 입장 금액 : %d".formatted(ENTRY_FEE);
	String resultSeniorDiscount = "당신은 우대요금 연장자이므로 할인(%d 원)이 적용됩니다. 입장 금액 : %d".formatted(SENIOR_DISCOUNT, senior_discount_calc);
	String resultFatalError = "유효한 값을 입력해 주세요.";

	System.out.print(entryMesscustomerAge);

	if(sc.hasNextInt()) {
	int customerAge = sc.nextInt();
	sc.nextLine();
	if(customerAge >= customerAge_SENIOR) {System.out.print(resultSeniorDiscount); }
	else if(customerAge < customerAge_SENIOR){System.out.print(resultNormal);}
	}

	else{System.out.print(resultFatalError); return;}
	System.out.print(veterancyCheckMesscustomerAge);
	char veterancy = sc.next().charAt(0);
	sc.nextLine();

	if(veterancy == 'O' || veterancy == 'o') {System.out.print(veterancyCheckVailed);}
	else if((veterancy == 'O' || veterancy == 'o') && customerAge < customerAge_SENIOR) {System.out.print(veterancyCheckVailed);}
	else if(veterancy == 'X'|| veterancy == 'x') {System.out.println(veterancyCheckInvaild+resultNormal);}
	else if((veterancy == 'X'|| veterancy == 'x') && customerAge < customerAge_SENIOR) {System.out.print(resultSeniorDiscount);}
	else {System.out.println(resultFatalError); return;} // 유효성 검사 로직




	System.out.print("감사합니다.");

	sc.close();

	}

	} */