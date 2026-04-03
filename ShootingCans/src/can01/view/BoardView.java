package can01.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import can01.control.BoardController;
import can01.vo.Board;

public class BoardView {
	private BoardController bc = new BoardController();
	private Scanner sc = new Scanner(System.in);

	public void boardMenu() {
		while (true) {
			System.out.println("고객 건의함 입니다.");
			System.out.println("1. 게시글 리스트 조회");
			System.out.println("2. 게시글 작성.");
			System.out.println("3. 게시글 수정.");
			System.out.println("4. 게시글 삭제.");
			System.out.println("5. 게시글 찾기.");
			System.out.println("6. 돌아가기.");

			System.out.print("원하시는 메뉴를 선택해주세요.: ");
			String menu = sc.nextLine();

			switch (menu) {
			case "1":
				findAll();
				break;
			case "2":
				break;
			case "3":
				break;
			case "4":
				break;
			case "5":
				findById();
			case "6":
				sc.close();
				return;
			default:
				System.out.println("잘못된 접근입니다!");

			}

		}

	}

	private void findAll() {

		List<Board> boards = bc.findAll();

		if (boards.isEmpty()) {
			System.out.println("게시글이 존재하지 않습니다!");
			System.out.println("게시글을 작성하여 첫글을 작성해보세요.");
			System.out.println("비정상적인 게시글 작성 시 삭제 및 법적문제가 될 수 있습니다.");
		} else {
			System.out.println("==========================================================================================");
			boards.stream().map(b -> b.getBoardNo() + "||" + b.getBoardTitle() + "||" + b.getBoardWriter() + "||"
					+ b.getBoardContent() + "||" + "" + b.getCreateDate()).forEachOrdered(System.out::println);
			System.out.println("==========================================================================================");
		}

	}

	private void findById() {
		findAll();	
		System.out.print("상세보기 하실 게시글 번호를 입력해주세요: ");
		int boardNo = 0;
		
		try {
		boardNo = sc.nextInt();
		sc.nextLine();
		}
		catch(InputMismatchException e) {
			
			System.out.println("게시글 번호는 숫자만 입력이 가능합니다."); 
			sc.nextLine();
			return;
		}
		Board board = bc.findById(boardNo);

	}

}
