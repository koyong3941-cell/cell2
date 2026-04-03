package can01.control;

import java.util.List;

import can01.model.dto.BoardDto;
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
	
	public void saveBoard(BoardDto board){
		bs.saveBoard(board);
	
	}
	
	public Board updateBoard(int boardNo, BoardDto board) {
		return bs.updateBoard(boardNo, board);
	}
	
	public int deleteboard(int boardNo) {
		return bs.deleteboard(boardNo);
		
	}
	
	
}

