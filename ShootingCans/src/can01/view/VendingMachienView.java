package can01.view;

import java.util.Scanner;

import can01.vo.Goods;

public class VendingMachienView {
	
	Scanner sc = new Scanner(System.in);
	Goods setGoods = new Goods();

	// 배열 정보를 파라미터화(*기존 콘트롤에서 Goods[] inventory = vs.getVendingMachineInventory();로 가져온 정보를 파라미터화 해 던져줌)
	public void mainMenu(Goods[] inventory) { // 리펙터링 : (TBD)케이스문으로 묶고 for로 array별 품목 솎아내고 getinfo로 처리 > 제작완료
		
		System.out.print("해먼드 로보틱스 오토 벤딩 시스템 가동..3..2..1, 가동 성공\n상품 카테고리를 골라 주세요 :");
		System.out.println("\n1.일반식품\n2.신선식품\n3.기타상품");
		int targetIndex = -1;
		
		
		int choice = sc.nextInt();
		System.out.println("상품 카테고리"); // i와 C로 다중 변수 선언
		switch(choice) {
		case 1 : for(int i = 0, C = 1; i <=2; i++, C++
										) {
			System.out.println(C+". 상품명:"+inventory[i].getGoodsName()+" 가격: "+inventory[i].getGoodsPrice()+"원"+" 재고: "+ 
					inventory[i].getGoodsLeftCount()+"개");}; break;
		case 2 :for(int i = 3, C = 1; i <=5; i++, C++ ) {
				System.out.println(C+". 상품명:"+inventory[i].getGoodsName()+" 가격: "+inventory[i].getGoodsPrice()+"원"+" 재고: "+ 
						inventory[i].getGoodsLeftCount()+"개");}; break;		
		case 3 : for(int i = 6, C=1; i <=8; i++, C++ ) {
			System.out.println(C+". 상품명:"+inventory[i].getGoodsName()+" 가격: "+inventory[i].getGoodsPrice()+"원"+" 재고: "+ 
					inventory[i].getGoodsLeftCount()+"개");}; break;
		default : System.out.println("잘못된 요청입니다."); return;}
		
		System.out.print("※상품을 골라주세요: ");
		int menuNo = sc.nextInt();
		int purchaseSyncro = 0;
    	
		switch(choice)
    	{ case 1 -> purchaseSyncro = 0 + (menuNo-1);  // 일반 0~2
    	  case 2 -> purchaseSyncro = 3 + (menuNo-1); 	// 신선 3~5
    	  case 3 -> purchaseSyncro = 6 + (menuNo-1); // 기타 6~8
    	  default -> {System.out.println("잘못된 요청입니다."); return;}
    	}

		
		System.out.print("구매할 개수를 입력해 주세요: ");
		int purchaseAmount = sc.nextInt();
    	sc.nextLine();
    	
    	Goods selectedItem = inventory[purchaseSyncro];
    	selectedItem.setGoodsPurchaseCount(purchaseAmount);	

		
		System.out.println(selectedItem.finalInfo());
		

		
		/* for (int i = 0; i <=8; i++) {System.out.println((i+1)+" "+ inventory[i].getGoodsName());}
		int transit1 = sc.nextInt();
		sc.nextLine();
		
		if (transit1 > 9 || transit1 <= 0) {System.out.println("지정된 번호에 맞게 데이터를 입력해주세요."); return;}
		Goods selectedGoods = inventory[transit1 - 1];
		if(selectedGoods!=null) {System.out.println("품목: "+selectedGoods.getGoodsName()+" 가격: "+selectedGoods.getGoodsPrice()+
				" 남은재고: "+selectedGoods.getGoodsLeftCount());} */ //레거시 코드
		
		
		/*
		if (transit1 > 4 || transit1 <= 0) {System.out.print("지정된 색인에 맞게 데이터를 입력해주세요."); return;}
		else if(transit1 == 1) {System.out.println("일반식품");
		for(int i = 0; i <=2; i++) {System.out.println((i+1)+inventory[i].getGoodsName());
			}
		}
		else if(transit1 == 2) {System.out.println("신선식품\n"); }
		else if(transit1 == 3) {System.out.println("생필품\\n"); }
		else {sc.close();}
	
		int transit2 = sc.nextInt();
		if (transit2 > 4 || transit2 <= 0) {System.out.print("지정된 색인에 맞게 데이터를 입력해주세요."); return;} */
	
	}
		// TBD 수정 전 주말 간 리스트 확장 및 선택 가능하게 구현 예정
		

}
