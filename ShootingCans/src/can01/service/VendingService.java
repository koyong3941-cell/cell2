package can01.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import can01.vo.FreshFood;
import can01.vo.Goods;
import can01.vo.HouseHoldGoods;

public class VendingService {
	private List<Goods> vendingMachineInventory = new ArrayList<>();
	private long goodsFilter;
	private long freshFoodFilter;
	private long houseHoldGoodsFilter;
	private static final int adminPassword = 1234;
	

	public void inventory() {
		vendingMachineInventory.add(new Goods("일반식품", "슬릭커즈", 2500, 12));	
		vendingMachineInventory.add(new Goods("일반식품", "정어리 통조림", 4500, 10));
		vendingMachineInventory.add(new Goods("일반식품", "라면땅", 1200, 12));
		vendingMachineInventory.add(new Goods("일반식품", "타르콜라", 1450, 0));
		vendingMachineInventory.add(new FreshFood("신선식품", "당근", 1200, 4, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory.add(new FreshFood("신선식품", "우유 한 팩", 2300, 6, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory.add(new FreshFood("신선식품", "솔티 도그 소고기 소세지", 3500, 2, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods("기타상품", "루키 스트라이크", 4500, 5, false, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods("기타상품", "댄 재키얼 위스키", 45000, 5, true, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods("기타상품", "그래픽 카드", 450000, 1, false, OffsetDateTime.now().plusDays(60)));
	}

	public List<Goods> getVendingMachineInventory() {
		return vendingMachineInventory;
	}

	public long getGoodsFilter() {
		return vendingMachineInventory.stream()
	            .filter(item -> "일반식품".equals(item.getCategory()))
	            .count();
	}

	public void setGoodsFilter(long goodsFilter) {
		this.goodsFilter = goodsFilter;
	}

	public long getFreshFoodFilter() {
		return vendingMachineInventory.stream()
	            .filter(item -> "신선식품".equals(item.getCategory()))
	            .count();
	}

	public void setFresFoodFilter(long fresFoodFilter) {
		this.freshFoodFilter = fresFoodFilter;
	}

	public long getHouseHoldGoodsFilter() {
		return vendingMachineInventory.stream()
	            .filter(item -> "기타상품".equals(item.getCategory()))
	            .count();
	}

	public void setHouseHoldGoodsFilter(long houseHoldGoodsFilter) {
		this.houseHoldGoodsFilter = houseHoldGoodsFilter;
	}

	public static int getAdminpassword() {
		return adminPassword;
	}

	
	
	}
			
			
			
			
			
	
	
	
	

	


