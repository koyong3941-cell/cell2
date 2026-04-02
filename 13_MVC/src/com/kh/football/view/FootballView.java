package com.kh.football.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.kh.football.controller.FootballController;
import com.kh.football.model.dto.FootballPlayerDto;
import com.kh.football.model.vo.FootballPlayer;

// 시각적인 부분, 화면 입/출력
// HTML, CSS 없이 구동을 위해 어쩔 수 없어서 쓰는..
public class FootballView {
	Scanner sc = new Scanner(System.in);
	private FootballController fc = new FootballController();
	
	//프로그램 실행 시 보여줄 화면을 출력해주는 기능
	public void mainMenu() {
		// 축구선수 CRUD
		// Create : 사용자에게 축구선수 이름, 포지션, 등번호 입력 받아 저장하는 것
		// Read : 생성된 선수의 축구 선수 조회
		// Update : 기등록된 선수 정보 업데이트
		// Delete : 기등록된 선수 정보 삭제
		
		while(true) {
			System.out.println();
			System.out.println("축구 선수 관리 프로그램입니다.");
			System.out.println("1. 축구선수 전체 조회하기"); 
			System.out.println("2. 축구선수 추가하기");
			// 사용자가 입력한 값을 저장소에 저장 > 방법이 없음
			System.out.println("3. 축구선수 수정하기");
			System.out.println("4. 축구선수 삭제하기");
			// 축구선수 삭제
			System.out.println("0. 프로그램 종료하기.");
			System.out.println();
			System.out.print("기능 사용을 위해 카테고리 번호를 입력해주세요 > ");
			int menu = 0;
			
				try{
				menu = sc.nextInt();
				sc.nextLine(); }
				catch(InputMismatchException e) {
					sc.nextLine();
					System.out.println("숫자만 입력하세요.");
					continue;
				}
			
			
			switch(menu) {
				case 0 : System.out.println("프로그램을 종료합니다."); 
				case 1 : selectAll(); break;
				case 2 : addFootballPlayer(); break;
				case 3 : updateFootballPlayer(); break; 
				default :System.out.println("메뉴가 없습니다..");

			}
		}
	}
	// 선수 정보 출력 메서드
	private void selectAll() {
		// 사용자에게 값 입력 받기, 모델에서 받은 값 출력
		List<FootballPlayer> list = fc.selectAll();
		
		/* // list의 필드로 있는 배열의 인덱스를 Vo의 주소값을 참조하여 필드에 출력
		String name = list.get(0).getName() ;
		String position = list.get(0).getPosition();
		Integer backNumber = list.get(0).getBackNumber();
		
		System.out.println("선수의 정보");
		System.out.println("이름"+name);
		System.out.println("포지션"+position);
		System.out.println("번호"+backNumber); */
		
		if(!list.isEmpty()) {
				System.out.println("선수 정보 확인");
			for(FootballPlayer fp : list) {
				System.out.println("선수 ID: " + fp.getId());
				System.out.println("선수 이름: " + fp.getName());
				System.out.println("선수 포지션: " + fp.getPosition());
				System.out.println("선수 번호: " + fp.getBackNumber());
				
			}
			
			
		}
		else {
			System.out.println("등록된 축구 선수가 없습니다.");
			System.out.println("새로운 선수를 등록해 주세요.");	
			System.out.println("이상입니다.");
		
		
		}
		
	}
	

	private void addFootballPlayer() {
		//뷰가 해야할 일
		// 1. 입력값 받기
		// 2. 모델에서 받은 값 출력
		System.out.print("선수 이름 입력 : "); //int id, String name, String position, Integer backNumber
		String name = sc.nextLine();
		System.out.print("선수 포지션 입력 : ");
		String position = sc.nextLine();
		System.out.print("선수 등 번호 입력 : ");
		int backNumber = 0;
		try {
		backNumber = sc.nextInt(); sc.nextLine();}
		catch(InputMismatchException e) {
			sc.nextLine();
			System.out.println("등 번호는 숫자만 입력할 수 있습니다.");
			return;
		}
	
	}
	public void addFootballPlayer(String name, String position, Integer backNumber) {
			FootballPlayer fp = fc.addFootballPlayer(
					new FootballPlayerDto(name, position, backNumber));
		
	// 성공 / 실패 여부 판별 한 뒤
	// 각각 맞는 출력문 작성 
	
			if(fp != null) {
				selectAll();	
			} else {
				System.out.println("선수등록에 실패했습니다, 관리자에게 문의하세요.	");
			}
	}
			public void updateFootballPlayer(){
			
				// 모두 바꾸는 기능
				//선수를 어떻게 식별할 것인가? > ★ ID를 알 수 없으니 코드 리팩터링 진행해야 함
		
				selectAll();	
				System.out.println("어떤 선수의 정보를 수정하시겠습니까?");	
				System.out.print("선수의 ID를 입력해주세요: ");
				// 아이디 이름 포지션 등번호

				try {
				int id = Integer.parseInt(sc.nextLine());
				
				// 1. 입력 받은 아이디 값을 가지고 서비스까지가서 id가 있는지 확인
				// 있으면 하단의 코드 수행 없으면 return > List 주소 받는 메소드를 구현 > Service
				
				// 2. 입력 받은 아이디 값이 있던지 없던지 그냥 다 받고 서비스 가서 작업 실행. id값을 들고가서 서비스까지가서 서비스에 검증 로직 작성
				boolean result = fc.idCheck(id);
				if(!result) {
					System.out.println("존재하지 않는 ID입니다.");
					return;
				}
				
				System.out.print("선수의 이름을 입력해주세요: ");
				String name = sc.nextLine();
				System.out.print("선수의 포지션을 입력해주세요: ");
				int position = sc.nextInt();
				System.out.print("선수의 둥번호를 입력해주세요: ");
				int backNumber = Integer.parseInt(sc.nextLine());
				
				// 3개의 밸류 값 서비스단으로 다시 보내야함
				fc.updateFootballPlayer(id, new FootballPlayerDto(name, position, backNumber));
		
				}
				catch(NumberFormatException e) {
					System.out.println("올바른 값을 입력해주세요.");
				} 
				}
				
				private void deleteFootballPlayer() {
					System.out.println();
					System.out.println("등록된 축구 선수를 삭제하시겠습니까?");
					selectAll();
					System.out.println("해제할 선수를 입력해주세요.");
					int id = 0;
					try
					{id = sc.nextInt();
					sc.nextLine();
						
					}
					catch(InputMismatchException e) {
						System.out.println("아이디 값은 숫자만 입력 가능합니다.");
						sc.nextLine();
						return;
					
					}
					boolean result = fc.deleteFootballPlayer(id);
					
					if(result != true) {
						System.out.println(result + "선수정보 삭제");
					}
					
					else {
						System.out.println("선수 정보를 찾을 수 없습니다!");
						
						
					}
				
				
				
				
				
				
				
				
				
				}
								
							
					}
						
					
					
					
					
				}
					


				}
