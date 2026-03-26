package can01.control;

import can01.service.VendingService;
import can01.view.VendingMachienView;
import can01.vo.Goods;

public class VendingMachineControl {
	private VendingService vs = new VendingService();
	private VendingMachienView view = new VendingMachienView();
		
	public void start() {
		vs.inventory();	// 초기화
		Goods[] inventory = vs.getVendingMachineInventory();// getter로 배열 참조 가져옴
		view.mainMenu(inventory); // view의 mainMenu를 호출해 기존 데이터를 때려박음

	}
	
	
}
