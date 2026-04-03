package can01.view;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import can01.control.BoardController;
import can01.service.VendingService;
import can01.vo.Goods;

public class VendingMachineView {
	Scanner sc = new Scanner(System.in);
	Goods setGoods = new Goods();

	public void mainMenu(List<Goods> inventory, VendingService vs) {
		BoardView bv = new BoardView();
		System.out.print("오토 벤딩 시스템 가동..3..2..1, 가동 성공\n상품 카테고리를 골라 주세요 :");
		System.out.println("\n1.일반식품\n2.신선식품\n3.기타상품\n4.게시판\n5.관리자 모드");

		int choice = sc.nextInt();
		long goodsNum = (int) vs.getGoodsFilter();
		long freshNum = (int) vs.getFreshFoodFilter();
		long houseGoodsNum = (int) vs.getHouseHoldGoodsFilter();

		System.out.println("상품 카테고리");

		switch (choice) {
		case 1 -> {
			for (int i = 0, b = 1; i < goodsNum && b <= goodsNum; i++, b++) {
				System.out.println(b + ".상품명: " + inventory.get(i).getGoodsName());
			}
		}
		case 2 -> {
			for (int i = (int) goodsNum , b = 1; i < (goodsNum + freshNum); i++, b++) {
				System.out.println(b + ".상품명: " + inventory.get(i).getGoodsName());
			}
		}
		case 3 -> {
			for (int i = (int) freshNum + (int) goodsNum, b = 1; i < (goodsNum + freshNum + houseGoodsNum); i++, b++) {
				System.out.println(b + ".상품명: " + inventory.get(i).getGoodsName());
			}
		}
		case 4 -> {
			bv.boardMenu(); return;
		}

		case 5 -> {
			findGoods(inventory, vs);
			return;
		}

		default -> {
			System.out.println("잘못된 요청입니다.");
			return;
		}
		}

		System.out.print("※상품을 골라주세요: ");
		int menuNo = sc.nextInt();
		int purchaseSyncro = 0;

		switch (menuNo) {
		case 1 -> purchaseSyncro = 0 + (menuNo - 1); // 일반 0~2
		case 2 -> purchaseSyncro = 3 + (menuNo - 1); // 신선 3~5
		case 3 -> purchaseSyncro = 6 + (menuNo - 1); // 기타 6~8
		default -> {
			System.out.println("잘못된 요청입니다.");
			return;
		}
		}

		System.out.print("구매할 개수를 입력해 주세요: ");
		int purchaseAmount = sc.nextInt();
		sc.nextLine();

		Goods selectedItem = inventory.get(purchaseSyncro);
		selectedItem.setGoodsPurchaseCount(purchaseAmount);

		System.out.println(selectedItem.finalInfo());

	}

	private void adminCheck() {
	}

	// Create
	private void goodsSave() {
	}

	// update
	private void goodsEdit() {
	}

	// delete
	private void goodsDelete() {
	}

	private void findGoods(List<Goods> findItem, VendingService vs) {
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
