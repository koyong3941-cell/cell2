package can01.control;

import java.util.List;

import can01.model.dao.goodsDao;
import can01.service.VendingService;
import can01.view.VendingMachineView;
import can01.vo.Goods;

public class VendingMachineControl {
	private VendingService vs = new VendingService();
	private VendingMachineView view = new VendingMachineView();
	private goodsDao gd = new goodsDao();

	public void start() {
		vs.inventory(); // 초기화
		List<Goods> inventory = vs.getVendingMachineInventory();// getter로 배열 참조 가져옴
		view.mainMenu(inventory, vs); // view의 mainMenu를 호출해 기존 데이터를 때려박음

	}
	
	public void goodsExportToTxt() {
		List<Goods> currentStock = vs.getVendingMachineInventory();
		gd.goodsExportToTxt(currentStock, vs);
	}
	
	public void findGoods() {
		List<Goods> findItem = vs.getVendingMachineInventory();
		view.findGoods(findItem, vs);
	}

	public void checkTypeVal() {
		List<Goods> findItem = vs.getVendingMachineInventory();
		view.findGoods(findItem, vs);
	}
	
}
