package can01.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import can01.model.dto.BoardDto;
import can01.vo.Board;

public class BoardService {
	private List<Board> boards = new ArrayList();
	Date nowDate = new Date();
	private int id;

	{
		//int boardNo, String boardTitle, String boardContent, String boardWriter, String password, String createDate
		boards.add(
				new Board(++id, "첫글.", "첫글이랄까나", "관리자", "1234", new SimpleDateFormat("yyy-mm-dd").format(new Date())));
		boards.add(
				new Board(++id, "Eagle.", "These fellas have an one way ticket!",
						"관리자", "2345", new SimpleDateFormat("yyy-mm-dd").format(new Date())));

	}

	public List<Board> findAll(){
		
		return boards;
		
	}
	
	public Board findById(int boardNo){
		return boards.stream()
					.filter(b -> b.getBoardNo() == boardNo)
					.findFirst()
					.orElse(null);
		
	}
	
	public void saveBoard(BoardDto board) {
		// Validation Check: title, content, writer, password
		
		board.add(new Board(++id, board.getBoardTitle(),
									board.getBoardContent(), 
									board.getBoardWriter(),
									board.getPassword(),
									new SimpleDateFormat("yyyy-MM-dd")
									.format(nowDate)));
		
	}
	
	public Board updateBoard(int boardNo, BoardDto board) {
		int index = 0;
		for(int i =0; i<boards.size(); i++) {
			if(boards.get(i).getBoardNo()==boardNo) {
				index = i;
		}
		}
		
		Board b = boards.get(index);
		
		if (b.getBoardWriter().equals(board.getBoardWriter()) &&
		b.getPassword().equals(board.getPassword())){boards.set(index,
			new Board(boardNo, board.getBoardTitle(), board.getBoardContent(), board.getBoardWriter(), board.getPassword(),
					board.getCreateDate()));
		return boards.get(index);
		}
		return null;
	}
	
	public int deleteboard(int boardNo) {
		// 삭제 성공 시 1 반환
		// 삭제 실패 시 0 반환
		if(boardNo < 0) {
			return 0;
		}
		int index = -1;
		for(int i = 0; i < boards.size(); i++) {
			if(boards.get(i).getBoardNo()== boardNo) {
				index = i;
				break;
			}
		}
		
		if(index > -1) {
			boards.remove(index);
			return 1;
		}
		return 0;
	}
		
	
	
	
}


