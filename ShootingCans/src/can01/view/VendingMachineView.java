package can01.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import can01.control.VendingMachineControl;
import can01.model.dao.goodsDao;
import can01.service.VendingService;
import can01.vo.Board;
import can01.vo.Goods;

public class VendingMachineView {
	Scanner sc = new Scanner(System.in);
	Goods setGoods = new Goods();

	public void mainMenu(List<Goods> inventory, VendingService vs, VendingMachineControl vmc, goodsDao gd) {
		BoardView bv = new BoardView();
		System.out.print("오토 벤딩 시스템 가동..3..2..1, 가동 성공\n상품 카테고리를 골라 주세요 :");
		System.out.println("\n1.일반식품\n2.신선식품\n3.기타상품\n4.상품 조회\n5.게시판\n6.관리자 모드");


		long goodsNum = (int) vs.getGoodsFilter();
		long freshNum = (int) vs.getFreshFoodFilter();
		long houseGoodsNum = (int) vs.getHouseHoldGoodsFilter();

		System.out.println("상품 카테고리");
		int choice = sc.nextInt();
		switch (choice) {
		case 1 -> {
			for (int i = 0; i < goodsNum; i++) {
				System.out.println(inventory.get(i).getCategoryNum() + ".상품명: " + inventory.get(i).getGoodsName()+ " 상품 가격(원): " +
				inventory.get(i).getGoodsPrice() + " 남은 재고(개): " + inventory.get(i).getGoodsLeftCount());
			}
		}
		case 2 -> {
			for (int i = (int) goodsNum; i < (goodsNum + freshNum); i++) {
				System.out.println(inventory.get(i).getCategoryNum() + ".상품명: " + inventory.get(i).getGoodsName()+ " 상품 가격(원): " +
						inventory.get(i).getGoodsPrice() + " 남은 재고(개): " + inventory.get(i).getGoodsLeftCount());
			}
		}
		case 3 -> {
			for (int i = (int) freshNum + (int) goodsNum; i < (goodsNum + freshNum + houseGoodsNum); i++) {
				System.out.println(inventory.get(i).getCategoryNum() + ".상품명: " + inventory.get(i).getGoodsName()+ " 상품 가격(원): " +
						inventory.get(i).getGoodsPrice() + " 남은 재고(개): " + inventory.get(i).getGoodsLeftCount());
			}
		}
		case 4 -> {
			findGoods(inventory); return;
		}
		
		
		case 5 -> {
			bv.boardMenu(); return;
		}

		case 6 -> {
			adminCheck(inventory, vs, vmc);
			return;
		}

		default -> {
			System.out.println("잘못된 요청입니다.");
			return;
		}
		}

		System.out.print("※상품을 골라주세요: ");
		int menuNo = sc.nextInt();
		int targetIndex = -1;

		if (choice == 1) {
		    targetIndex = menuNo - 1;
		}
		else if(choice == 2) {
			targetIndex = (int)goodsNum + (menuNo-1);
		}
		else if(choice == 3) {
			targetIndex = (int)(goodsNum +freshNum)+ (menuNo-1);
		}


		System.out.print("구매할 개수를 입력해 주세요: ");
		int purchaseAmount = sc.nextInt();
		sc.nextLine();

		Goods selectedItem = inventory.get(targetIndex);
		selectedItem.setGoodsPurchaseCount(purchaseAmount);

		System.out.println(selectedItem.finalInfo());

	}

	private void adminCheck(List<Goods> inventory, VendingService vs, VendingMachineControl vmc) {
		System.out.println("관리자 모드 진입을 위해 비밀번호를 입력해주세요");
		System.out.print("비밀번호: ");
		int adminPw = sc.nextInt();
		sc.nextLine();
		
		
		if(vmc.adminCheck(adminPw)) {
			System.out.print("관리자 인증 완료 메뉴를 선택해주세요 : ");
			System.out.println("\n1. 제품 추가\n2. 제품 수정\n3. 제품 삭제");
			
		}
		else{System.out.println("비밀번호가 일치하지 않습니다 다시 시도해 주십시오");
		}
		
		int adminChoice = sc.nextInt();
		switch (adminChoice) {
		case 1 -> goodsSave(vmc);
		case 2 -> goodsEdit(vmc);
		case 3 -> goodsDelete(inventory, vmc); 
		case 4 -> goodsExportToTxt(inventory); 
		
		}
		
	}

	// Create
	private void goodsSave(VendingMachineControl vmc) {
		System.out.println("상품 추가 에디터입니다.");
		System.out.print("상품명을 입력해주세요: \n");
		String goodsName = sc.nextLine();
		System.out.print("상품 카테고리를 입력해주세요: ");
		String goodsCategory = sc.nextLine();
		System.out.print("상품 가격을 입력해주세요: ");
		int goodsPrice = sc.nextInt();
		System.out.print("초기 재고를 입력해주세요: ");
		int goodsCount = sc.nextInt();
		sc.nextLine();
		
		vmc.goodsSave(new Goods(0, goodsName, goodsCategory, goodsPrice, goodsCount));
		
		return;
	}

	// update
	private void goodsEdit(VendingMachineControl vmc) {
		System.out.print("수정하실 상품을 정확히 입력해주세요.: ");
		String goodsName;
		try {
			goodsName = sc.nextLine();
		sc.nextLine();
		}
		catch(InputMismatchException e) {
			System.out.println("상품은 문자만 가능합니다.");
			sc.nextLine();
			return;
		}
	
			System.out.print("수정할 상품 카테고리를 입력해주세요");
			String category = sc.nextLine();
			System.out.print("수정할 상품명을 입력해주세요");
				goodsName = sc.nextLine();
			System.out.print("수정할 상품명 입력해주세요: ");
			String goodsPrice = sc.nextLine();
			System.out.print("수정할 재고를 입력해주세요: ");
			String goodsLeftCount = sc.nextLine();
	
		}
		
	

	// delete
	private void goodsDelete(List<Goods> currentStock, VendingMachineControl vmc) {
		System.out.print("삭제할 상품의 번호를 입력해 주세요.: ");
		int deleteNo = 0; 
		try {
			deleteNo = sc.nextInt();
			}catch(InputMismatchException e) {
			System.out.println("상품 번호에는 숫자만 입력할 수 있습니다.");
			sc.nextLine();
			return;
		}
		int result = vmc.goodsDelete(deleteNo);
		if (result > 0) {
			System.out.println("제품 삭제 성공.");
		}
		else {
			System.out.println("제품 삭제 실패.");
		}
	}
	
	// export
	private void goodsExportToTxt(List<Goods> currentStock) {
		
	}

	public void findGoods(List<Goods> findItem) {
		System.out.println("상품 조회 서비스입니다.");
		String typeVal;

		System.out.print("상품 이름을 입력해주세요: ");
		typeVal = sc.next();
		sc.nextLine();
		boolean isFound = false;

		for (Goods i : findItem) {
			if (i.getGoodsName().contains(typeVal)) {
				System.out.println("상품명: " + i.getGoodsName());
				isFound = true;
			}
		}

		if (!isFound) {
			System.out.println("조회된 상품 없음");

		}

	}

}
