package cri01.service;

import java.util.ArrayList;
import java.util.List;
import cri01.model.vo.Charger;
import cri01.model.vo.FastCharger;
import cri01.model.vo.SlowCharger;

public class ControlService {
	private List<Charger> chargerInventroy = new ArrayList();
	
	public void chargeList() {
		chargerInventroy.add(new Charger("에뮬 충전기",01,01,"벽부형")); //(String stationName, Integer sid, Integer cid, String chargerType)
		chargerInventroy.add(new SlowCharger("태백 휴게소",45,01,"완속",false)); // boolean isLocal; // 오프라인 충전 여부
		chargerInventroy.add(new FastCharger("한라산 중산간 휴게소",01,01,"급속",true)); // isDualCharge; // 동시 충전 여부
		

	}

	public List<Charger> getChargerInventroy() {
		return chargerInventroy;
	}

	
	
	
	
	

}
