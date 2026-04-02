package can01.service;

import java.time.OffsetDateTime;

import can01.vo.FreshFood;
import can01.vo.Goods;
import can01.vo.HouseHoldGoods;

public class VendingService {
	private Goods[] vendingMachineInventory = new Goods[9];
	public void inventory() {

	vendingMachineInventory[0] = new Goods("일반식품", "슬릭커즈", 2500, 12);
	vendingMachineInventory[1] = new Goods("일반식품","정어리 통조림", 4500, 10);
	vendingMachineInventory[2] = new Goods("일반식품","라면땅", 1200, 12);
	vendingMachineInventory[3] = new FreshFood("신선식품", "당근", 1200 ,4, OffsetDateTime.now().plusDays(60));
	vendingMachineInventory[4] = new FreshFood("신선식품", "우유 한 팩",2300 ,6 , OffsetDateTime.now().plusDays(60));
	vendingMachineInventory[5] = new FreshFood("신선식품", "솔티 도그 소고기 소세지",3500, 2, OffsetDateTime.now().plusDays(60));
	vendingMachineInventory[6] = new HouseHoldGoods("기타상품", "루키 스트라이크", 4500, 5, false, OffsetDateTime.now().plusDays(60));
	vendingMachineInventory[7] = new HouseHoldGoods("기타상품", "댄 재키얼 위스키", 45000, 5, true, OffsetDateTime.now().plusDays(60));
	vendingMachineInventory[8] = new HouseHoldGoods("기타상품", "그래픽 카드", 450000, 1, false, OffsetDateTime.now().plusDays(60));
	}
	public Goods[] getVendingMachineInventory() {
        return vendingMachineInventory;
    	}
	

}
