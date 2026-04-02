package com.kh.football.controller;

import java.util.List;

import com.kh.football.model.dto.FootballPlayerDto;
import com.kh.football.model.service.FootballService;
import com.kh.football.model.vo.FootballPlayer;

// view 와 모델 사이에서 중간다리 역할
public class FootballController {
	private FootballService fs = new FootballService();
		
	
	// 뷰에서 축구선수들 값 출력하기 위해 호출하는 메서드
	public List<FootballPlayer> selectAll() {
		fs.selectAll();
		List<FootballPlayer> list = fs.selectAll();
		return list;
	}
	
	/*
	cs.chargeList(); // cs의 리스트를 가져와라
	List<Charger> chargeInfo = cs.getChargerInventroy(); // charger 데이터 타입의 리스트 정보는 cs에서 얻는다
	View.mainMenu(chargeInfo); */
	
	public FootballPlayer addFootballPlayer(FootballPlayerDto fpd){
		return fs.addFootballPlayer(fpd);}
		
	public boolean idCheck(int id){
		return fs.idCheck(id);
	}
	
	public void updateFootballPlayer(int id, FootballPlayer player) {
		fs.updateFootballPlayer(id, player);
	}
	public void deleteFootballPlayer(int id) {
		fs.deleteFootballPlayer(id);
	}
	
	
}
