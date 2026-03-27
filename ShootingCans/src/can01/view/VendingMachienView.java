package can01.view;

import java.util.Scanner;

import can01.vo.Goods;

public class VendingMachienView {
	Scanner sc = new Scanner(System.in);
	

	// 배열 정보를 파라미터화(*기존 콘트롤에서 Goods[] inventory = vs.getVendingMachineInventory();로 가져온 정보를 파라미터화 해 던져줌)
	public void mainMenu(Goods[] inventory) {
		System.out.print("상품을 골라 주세용 : "+"\n");
		for (int i = 0; i <=8; i++) {System.out.println((i+1)+" "+ inventory[i].getGoodsName());}
		int transit1 = sc.nextInt();
		sc.nextLine();
		
		if (transit1 > 9 || transit1 <= 0) {System.out.println("지정된 번호에 맞게 데이터를 입력해주세요."); return;}
		Goods selectedGoods = inventory[transit1 - 1];
		if(selectedGoods!=null) {System.out.println("품목: "+selectedGoods.getGoodsName()+" 가격: "+selectedGoods.getGoodsPrice()+
				" 남은재고: "+selectedGoods.getGoodsLeftCount());}
		
		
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
		
		

	public void saveMenu() {
		
		String goodsName = sc.next();
		System.out.print("" + goodsName);
		String goodsPrice = sc.next();
		System.out.print("" + goodsPrice);
		Goods saveGoods = new Goods(goodsName, goodsPrice);	 
		System.out.print(saveGoods.finalInfo());
	}
	

}
