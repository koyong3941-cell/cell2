package can01.vo;

import java.time.OffsetDateTime;

public class HouseHoldGoods extends Goods {

	private boolean isEdible; // 식품/비식품 확인
	private OffsetDateTime expireDate = OffsetDateTime.now().plusDays(60); // 현재날짜(생산일이라 가정)+60(유통기한)

	public HouseHoldGoods() {
	} // 기본 생성자

	public HouseHoldGoods(int categoryNum, String category, String goodsName, int goodsPrice, int goodsLeftCount, boolean isEdible,
			OffsetDateTime expireDate) { // 생성자
		super(categoryNum, category, goodsName, goodsPrice, goodsLeftCount);
		this.isEdible = isEdible;
		this.expireDate = expireDate;
	}

	@Override
	public String finalInfo() {
		String houseHoldInfo = super.finalInfo();
		if (isEdible) {
			return houseHoldInfo + "\n[유통기한]%s 까지 드세요".formatted(expireDate); // 먹을 수 있는 상품일 경우 유통기한 리턴해줌
		}
		return houseHoldInfo; // 일반적인 문구 리턴
	}

}
