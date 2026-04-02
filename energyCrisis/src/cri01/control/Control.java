package cri01.control;


import java.util.List;
import cri01.model.vo.Charger;
import cri01.service.ControlService;
import cri01.view.View;

public class Control {	
ControlService cs = new ControlService();
	
	public void start() {
		
		cs.chargeList(); // cs의 리스트를 가져와라
		List<Charger> chargeInfo = cs.getChargerInventroy(); // charger 데이터 타입의 리스트 정보는 cs에서 얻는다
		View.mainMenu(chargeInfo); // 얻은 정보를 view 메인메뉴 메서드에 넣는다.
		
		
	}
	
	

}
