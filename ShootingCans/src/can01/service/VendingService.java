package can01.service;

import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import can01.model.dto.BoardDto;
import can01.vo.Board;
import can01.vo.FreshFood;
import can01.vo.Goods;
import can01.vo.HouseHoldGoods;

public class VendingService {
	private List<Goods> vendingMachineInventory = new ArrayList<>();
	private long goodsFilter;
	private long freshFoodFilter;
	private long houseHoldGoodsFilter;

	public void inventory() {
		vendingMachineInventory.add(new Goods(1, "일반식품", "슬릭커즈", 2500, 12));	
		vendingMachineInventory.add(new Goods(2, "일반식품", "정어리 통조림", 4500, 10));
		vendingMachineInventory.add(new Goods(3, "일반식품", "라면땅", 1200, 12));
		vendingMachineInventory.add(new Goods(4, "일반식품", "타르콜라", 1450, 1));
		vendingMachineInventory.add(new FreshFood(1, "신선식품", "당근", 1200, 4, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory.add(new FreshFood(2, "신선식품", "우유 한 팩", 2300, 6, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory.add(new FreshFood(3, "신선식품", "솔티 도그 소고기 소세지", 3500, 2, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods(1,"기타상품", "루키 스트라이크", 4500, 5, false, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods(2, "기타상품", "댄 재키얼 위스키", 45000, 5, true, OffsetDateTime.now().plusDays(60)));
		vendingMachineInventory
				.add(new HouseHoldGoods(3, "기타상품", "그래픽 카드", 450000, 1, false, OffsetDateTime.now().plusDays(60)));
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
	
	public Goods goodsEdit(int categoryNum, Goods goods) {
		for(int i =0; i< vendingMachineInventory.size(); i++) {
			if(vendingMachineInventory.get(i).getCategoryNum()== goods.getCategoryNum() && vendingMachineInventory.get(i).getCategory() == goods.getCategory()) {
				categoryNum = -1;
		}
		}
			
		Goods g = vendingMachineInventory.get(categoryNum);
		
		if (g.getGoodsName().equals(goods.getGoodsName()) &&
		g.getCategory().equals(goods.getCategory())){vendingMachineInventory.set(categoryNum,
			new Goods(goods.getCategoryNum(), goods.getCategory(), goods.getGoodsName(), goods.getGoodsPrice(), goods.getGoodsLeftCount()));
		return vendingMachineInventory.get(categoryNum);
		}
		return null;
	}
	
	
	
	
	public void goodsSave(Goods goods) {
		int newCategoryNum = vendingMachineInventory.size() + 1;
		
		vendingMachineInventory.add(new Goods(
									newCategoryNum,
									goods.getGoodsName(),
									goods.getCategory(), 
									goods.getGoodsPrice(),
									goods.getGoodsLeftCount()));
	
		System.out.println("상품 등록 성공");
	}
	

	public int deleteGoods(int deleteNo) {
		if(deleteNo < 0) {
			return 0;
		}
		int index = -1;
		for(int i = 0; i < vendingMachineInventory.size(); i++) {
			if(vendingMachineInventory.get(i).getCategoryNum()== deleteNo) {
				index = i;
				break;
			}
		}
		
		if(index > -1) {
			vendingMachineInventory.remove(index);
			return 1;
		}
		return 0;
	}

	
	
	}
			
			

			
	
	
	
	

	


