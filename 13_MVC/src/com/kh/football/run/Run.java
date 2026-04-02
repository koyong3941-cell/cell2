package com.kh.football.run;

import com.kh.football.view.FootballView;

public class Run {
	public static void main(String[] args) {
	// mvc 패턴(Model, View, Controller)
	// 애플리케이션의 구조를 세 가지 요소로 분리하자
	// 라는 소프트웨어 아키텍처 디자인 패턴
	// 1. Model: 데이터 담당 // VO > 값을 담당 DAO > 데이터를 외부매체와 상호작용 // 서비스 => 서비스 알고리즘(비즈니스 로직) 담당 // DTO > 데이터 전송용도 
	// Entity > 테이블과의 매핑
		
	// 2. View : 사용자 인터페이스 담당
	// 사용자에게 정보 표시 / 사용자의 입력값을 받음
	// 모델에서 만들어진 데이터를 시각적으로 표현
	// 모델과 직접 상호작용하지 않음.
		
	// 3. Controller : Model과 View의 중간다리 역할
	// 사용자가 View에서 입력한 값을 모델에게 전달
	// View에서 일어난 처리작업 결과를 View로 반환
	
		
	// 금일 프로젝트 축구 선수 CRUD
		// C : Create, view 에서 만들어진 데이터를 축구선수 모양으로 만들고 저장
		// R : Read, 저장되어있는 축구선수들을 조회
		// U : Update, 저장되어있는 축구선수들의 값을 갱신
		// D : Delete, 저장되어있는 축구선수들의 데이터 삭제
		
		FootballView fb = new FootballView();
		
				fb.mainMenu();
		
		
		
	}
}
