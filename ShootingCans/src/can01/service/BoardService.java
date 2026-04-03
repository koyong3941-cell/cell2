package can01.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import can01.vo.Board;

public class BoardService {
	private List<Board> boards = new ArrayList();
	private int id;

	{
		//int boardNo, String boardTitle, String boardContent, String boardWriter, String password, String createDate
		boards.add(
				new Board(++id, "첫글.", "첫글이랄까나", "관리자", "1234", new SimpleDateFormat("yyy-mm-dd").format(new Date())));
		boards.add(
				new Board(++id, "Eagle.", "EAGLE", "관리자", "2345", new SimpleDateFormat("yyy-mm-dd").format(new Date())));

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
	
	
	
}


