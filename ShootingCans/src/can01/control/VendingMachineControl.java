package can01.control;

import java.util.List;

import can01.model.dao.goodsDao;
import can01.model.dto.BoardDto;
import can01.service.VendingService;
import can01.view.VendingMachineView;
import can01.vo.Goods;

public class VendingMachineControl {
	private VendingService vs = new VendingService();
	private VendingMachineView view = new VendingMachineView();
	private goodsDao gd = new goodsDao();
	private static final int ADMIN_PASSWORD = 1234;

	public void start() {
		vs.inventory(); // 초기화
		List<Goods> inventory = vs.getVendingMachineInventory();// getter로 배열 참조 가져옴
		view.mainMenu(inventory, vs, this, gd); // view의 mainMenu를 호출해 기존 데이터를 때려박음

	}
	
	public void goodsExportToTxt() {
		List<Goods> currentStock = vs.getVendingMachineInventory();
		gd.goodsExportToTxt(currentStock, vs);
	}
	
	public void findGoods() {
		List<Goods> findItem = vs.getVendingMachineInventory();
		view.findGoods(findItem);
	}

	
	
	public boolean adminCheck(int adminPw) {
		return ADMIN_PASSWORD == adminPw;

	}
	
	public Goods goodsEdit(int categoryNum, Goods goods) {
		return vs.goodsEdit(categoryNum, goods);
	}
	
	
	public void goodsSave(Goods goods){
		vs.goodsSave(goods);
	
	}
	
	public int goodsDelete(int deleteNo) {
		return vs.deleteGoods(deleteNo);
	}
	
	
	
	
	
}
