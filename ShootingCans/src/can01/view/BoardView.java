package can01.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import can01.control.BoardController;
import can01.model.dto.BoardDto;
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
				saveBoard();
				break;
			case "3": 
				updateBoard();
				break;
			case "4":
				deleteboard();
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
			System.out.println(
					"==========================================================================================");
			boards.stream().map(b -> b.getBoardNo() + "||" + b.getBoardTitle() + "||" + b.getBoardWriter() + "||"
					+ b.getBoardContent() + "||" + "" + b.getCreateDate()).forEachOrdered(System.out::println);
			System.out.println(
					"==========================================================================================");
		}

	}

	private void findById() {
		findAll();
		System.out.print("상세보기 하실 게시글 번호를 입력해주세요: ");
		int boardNo = 0;

		try {
			boardNo = sc.nextInt();
			sc.nextLine();
		} catch (InputMismatchException e) {

			System.out.println("게시글 번호는 숫자만 입력이 가능합니다.");
			sc.nextLine();
			return;
		}
		Board board = bc.findById(boardNo);

		while (true) {
			if (board != null) {
				System.out.println("게시글 번호: " + board.getBoardNo());
				System.out.println("제목: " + board.getBoardTitle());
				System.out.println("작성일: " + board.getCreateDate());
				System.out.println("작성자: " + board.getBoardWriter());
				System.out.println(
						"==========================================================================================");
				System.out.println("내용: " + board.getBoardContent());
				System.out.println(
						"==========================================================================================");

			} else { // board를 아예 참조 안 하는 방법
				System.out.println("존재하는 게시글이 없습니다. 다른 번호를 입력해주세요");
			}
			System.out.print("메뉴로 돌아가시려면 돌아가기를 입력하세요.");
			String exit = sc.nextLine();

			if ("돌아가기".equals(exit)) {
				break;

			}

		}

	}

	private void saveBoard() {

		// String title, String boardContent, String boardWriter, String password

		System.out.println("게시글 작성 서비스 입니다.");
		System.out.print("게시글의 제목을 입력해주세요: ");
		String title = sc.nextLine();
		System.out.print("게시글 내용을 입력해주세요: ");
		String content = sc.nextLine();
		System.out.print("게시글 작성자를 입력해주세요: ");
		String writer = sc.nextLine();
		System.out.print("게시글 비밀번호를 입력해주세요: ");
		String password = sc.nextLine();

		bc.saveBoard(new BoardDto(title, content, writer, password));

	}
	
	public void updateBoard() {
		findAll();
		System.out.println("게시글 수정 서비스입니다.");
		System.out.print("수정하실 번호를 입력해주세요.: ");
		int boardNo = 0;
		try {
		boardNo = sc.nextInt();
		sc.nextLine();
		}
		catch(InputMismatchException e) {
			System.out.println("게시글 번호는 숫자만 가능합니다.");
			sc.nextLine();
			return;
		}
		Board b = bc.findById(boardNo);
		
		if(b != null) {
			System.out.print("게시글 작성자를 입력해주세요: ");
			String writer = sc.nextLine();
			System.out.print("게시글의 비밀번호를 입력해주세요: ");
			String password = sc.nextLine();
			System.out.print("수정할 제목을 입력해주세요: ");
			String title = sc.nextLine();
			System.out.print("수정할 내용을 입력해주세요: ");
			String content = sc.nextLine();
			
			// 넘겨야할 값의 개수
			bc.updateBoard(boardNo,new BoardDto(title, content, writer, password));
			Board updateBoard = bc.updateBoard(boardNo, new BoardDto(title, content, writer, password));
			while (true) {
				if (updateBoard != null) {
					System.out.println("게시글 번호: " + updateBoard.getBoardNo());
					System.out.println("제목: " + updateBoard.getBoardTitle());
					System.out.println("작성일: " + updateBoard.getCreateDate());
					System.out.println("작성자: " + updateBoard.getBoardWriter());
					System.out.println(
							"==========================================================================================");
					System.out.println("내용: " + updateBoard.getBoardContent());
					System.out.println(
							"==========================================================================================");

				} else { // board를 아예 참조 안 하는 방법
					System.out.println("존재하는 게시글이 없습니다. 다른 번호를 입력해주세요");
				}
				System.out.print("메뉴로 돌아가시려면 돌아가기를 입력하세요.");
				String exit = sc.nextLine();

				if ("돌아가기".equals(exit)) {
					break;
				}
			}
			
		} else {
			System.out.println("존재하지 않는 게시글 번호입니다.");
		}
		
		
	}
	
	
	private void deleteboard() {
		System.out.print("삭제할 게시글 번호를 입력해 주세요.: ");
		int boardNo = 0; 
		try {
			boardNo = sc.nextInt();
			}catch(InputMismatchException e) {
			System.out.println("게시글에는 숫자만 입력할 수 있습니다.");
			sc.nextLine();
			return;
		}
		int result = bc.deleteboard(boardNo);
		if (result > 0) {
			System.out.println("게시글 삭제 성공.");
		}
		else {
			System.out.println("게시글 삭제 실패.");
		}
	}
	
	
	
}

