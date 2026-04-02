package cri01.view;

import java.util.List;

import cri01.model.vo.Charger;

public class View {

	
	public static void mainMenu(List<Charger> chargeInfo) {
		System.out.println("주식회사 플린트락 시스템 충전 정보 시스템 가동");
		
		if(chargeInfo == null) {
		System.out.println("시스템 정보가 없습니다."); return;
		
		} // for each문 사용
		for(Charger c : chargeInfo) {
			System.out.println(c.finalInfo());
			
		}
		
		
		
	}
	

}
