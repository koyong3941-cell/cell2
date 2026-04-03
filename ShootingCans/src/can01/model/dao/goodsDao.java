package can01.model.dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import can01.service.VendingService;
import can01.vo.Goods;

// 외부로 입/출력 담당하는 클래스
public class goodsDao {

	// 파일 출력을 위해 출력할 데이터, 파일명, 문자 스트림(+보조) 존재해야함.
	public void goodsExportToTxt(List<Goods> inventory, VendingService vs) {
	
		
		
		try(BufferedWriter wr = new BufferedWriter(new FileWriter("goods.txt"))){
			wr.write("Item List");

			for(Goods goods : inventory) {
				wr.write("상품 카테고리: " +goods.getCategory()+" 상품명: " + goods.getGoodsName() + " 상품 가격: " + goods.getGoodsPrice() + 
					" 재고 개수: " + goods.getGoodsLeftCount());
				wr.newLine();
			}
		}
			catch(IOException e){
				
				e.printStackTrace();
			}
			
			
			
			
			
		
	}

}
