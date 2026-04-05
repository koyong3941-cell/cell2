package can01.vo;

public class Goods {
	// 번호, 품명, 가격, 재고 수량, 할인여부
	private int categoryNum;
	private String goodsName; // 상품 이름
	private int goodsPrice;  // 가격
	private int goodsLeftCount; // 재고
	private int goodsPurchaseCount; // 구매 개수
	private String category;
	
	public Goods() {
	}
	
	public Goods(int categoryNum, String category, String goodsName, int goodsPrice, int goodsLeftCount) {
		this.categoryNum = categoryNum;
		this.category = category;
		this.goodsName = goodsName;
		this.goodsPrice = goodsPrice;
		this.goodsLeftCount = goodsLeftCount;
	}	
	
			public String finalInfo() {
				int currentGoodsCount = goodsLeftCount-goodsPurchaseCount;
				int goodsFinalPrice = goodsPrice*goodsPurchaseCount;
				if (goodsPurchaseCount > goodsLeftCount) {return "주문하신 상품(%s)의 수량보다 재고가 적어 구매가 취소되었습니다.남은 재고는 %d개 입니다."
						.formatted(goodsName, goodsLeftCount);} // 주문 숫자 > 재고 방어 로직
				else {return "상품(%s)의 주문 수량은 %d개 이며 개당 가격은 %,d원으로, 총 구매가는 %,d원입니다.\n 구매 후 상품의 남은 개수는 %d개 입니다."
						.formatted(goodsName, goodsPurchaseCount, goodsPrice, goodsFinalPrice, currentGoodsCount);
						}
	}

			public String getCategory() {
				return category;
			}
			public void setCategory(String category) {
				this.category = category;
			}
			public String getGoodsName() {
				return goodsName;
			}
			public void setGoodsName(String goodsName) {
				this.goodsName = goodsName;
			}
			public int getGoodsPrice() {
				return goodsPrice;
			}
			public void setGoodsPrice(int goodsPrice) {
				this.goodsPrice = goodsPrice;
			}
			public int getGoodsLeftCount() {
				return goodsLeftCount;
			}
			public void setGoodsLeftCount(int goodsLeftCount) {
				this.goodsLeftCount = goodsLeftCount;
			}
			public int getGoodsPurchaseCount() {
				return goodsPurchaseCount;
			}
			public void setGoodsPurchaseCount(int goodsPurchaseCount) {
				this.goodsPurchaseCount = goodsPurchaseCount;
			}

			public int getCategoryNum() {
				return categoryNum;
			}

			public void setCategoryNum(int categoryNum) {
				this.categoryNum = categoryNum;
			}

			public void add(Goods goods) {

				
			}
	
	
	
}
