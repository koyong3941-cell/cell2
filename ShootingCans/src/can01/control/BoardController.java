package can01.control;

import java.util.List;

import can01.service.BoardService;
import can01.vo.Board;

public class BoardController {
	private BoardService bs = new BoardService();
	
	
	public List<Board> findAll() {
		return bs.findAll();
	}
	
	public Board findById(int boardNo) {
		return bs.findById(boardNo);
		
	}
	
	
}
