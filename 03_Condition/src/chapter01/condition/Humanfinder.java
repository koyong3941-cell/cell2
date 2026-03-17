package chapter01.condition;

import java.util.Scanner;


public class Humanfinder {
	
	public static void humanswitch() {
		
	/*	String resultHumanSearch = "";
		String entryMessage = "검색할 이름을 입력해주세요. : ";
		Scanner sc = new Scanner(System.in);

			System.out.println(entryMessage);
				String humanInfo = sc.next();
				sc.nextLine();
			
					switch(humanInfo) {
					case "고길동" -> resultHumanSearch = "고길동 : 남성, 서울특별시, 도봉구 성문동 거주";
					case "신짱구" -> resultHumanSearch = "신짱구 : 남성, 서울특별시, 서초구 서초 3동 거주";
					case "알리아스" -> resultHumanSearch = "알리아스 :  남성, 거주기 알 수 없음(MIA)";
					case "둘리" -> resultHumanSearch = "둘리 : 미상, 서울특별시, 도봉구 성문동 거주";
					case "도라에몽" -> resultHumanSearch = "도라에몽 : 남성, 거주지 알 수 없음(MIA)";
					default -> resultHumanSearch = "정보 없음";
					
					}
					
			System.out.println(resultHumanSearch);
			sc.close();
			return; */
			
	}
	
	public void loginSystem() {
		// 기획/설계
		// 기획 > 뭘 만들지 정하는 것
		// 설계 > 어떻게 만들고(시니어) 기획때 정한 것을 어떻게 구현하고 만들지 정하는 것(주니어)	
		// 기능들을 많이 사용 > 분석 
								// 1. 무슨 값을?
								// 2. 무슨 연산을?
		
		// 로그인 기능 구현 > 기획은 끝
		// 설계 파트
		
		
		// 로그인 구현 시 필요한 값
		// 1. 사용자가 입력한 아이디 값 > 문자열
		// 2. 사용자가 입력한 비밀번호 값 > 문자열
		// 3. 무슨 값을 끝
		// 4. 로그인을 위해서 필요한 선행작업 : 회원가입
		
		//참조자료형 : 동등비교 연산자로 값을 비교하는 것이 불가능
		
		String id = "user01";
		String pw = "pass01";
		int failCount = 1;
		Scanner sc = new Scanner(System.in);

			System.out.println("SH Dynamics Login System \n"+ "ID : ");
				String userid = sc.next();

				System.out.println("SH Dynamics Login System \n"+ "PW : ");
					String userpw = sc.next();
						sc.nextLine();
						if(userid.equals(id) && userpw.equals(pw)) {
							System.out.println("로그인 성공");
						}
							else {System.out.println("아이디 혹은 비밀번호 불일치 5회 이상 실패 시 계정이 잠깁니다.");}

					}
					
			
		
			
		
		
		
		
		
		
		
		
		
		
	}
	
	
	

