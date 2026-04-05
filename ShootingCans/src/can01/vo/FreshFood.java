package can01.vo;

import java.time.OffsetDateTime;

public class FreshFood extends Goods {
	private OffsetDateTime expireDate = OffsetDateTime.now().plusDays(60); // 현재날짜(생산일이라 가정)+60(유통기한)

	public FreshFood() {
	}

	public FreshFood(int categoryNum, String category, String goodsName, int goodsPrice, int goodsLeftCount, OffsetDateTime expireDate) {
		super(categoryNum, category, goodsName, goodsPrice, goodsLeftCount);
		this.expireDate = expireDate;
	}

	@Override
	public String finalInfo() {
		String freshFoodInfo = super.finalInfo();
		if (freshFoodInfo.contains("총 구매가는")) {
			return freshFoodInfo + "\n[유통기한]%s 까지 드세요".formatted(expireDate);
		}
		return freshFoodInfo; // 일반 구매 문구 리턴
	}

}
