package com.kh.football.model.service;

import java.util.ArrayList;
import java.util.List;

import com.kh.football.model.dto.FootballPlayerDto;
import com.kh.football.model.vo.FootballPlayer;


// 축구선수 저장된걸 가지고 블라블라~ 
public class FootballService {
	// 정석적으로 가려면 DAO 클래스가 필요하지만, 규모가 커지기 때문에 Service 단에서 저장
	private List<FootballPlayer> list = new ArrayList();
	private int id;
	
	// 초기화 블럭
	{
		list.add(new FootballPlayer(++id, "손흥민", "공격수",7));
		list.add(new FootballPlayer(++id, "호날도", "공격수",7));
		list.add(new FootballPlayer(++id, "메시", "미드필더",10));
		
	}
	public List<FootballPlayer> getList() {
		return list;
	}
	public void setList(List<FootballPlayer> list) {
		this.list = list;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public FootballService(){
		
	}
	public List<FootballPlayer> selectAll() {
		return list;
	}
	
	public FootballPlayer addFootballPlayer(FootballPlayerDto fpd) {
		// 비즈니스 로직 == 의사결정코드
		
		// 1. 이름이 두 글자 이상
		// 2. 포지션 공격수/미드필더/수비수/골키퍼
		// 3. 등번호 0 이상
		// 개발 사지선다 : 출력문/변수/조건문/반복문
		if(fpd.getName().length() >= 2) {
		if("공격수".equals(fpd.getPosition()) || "미드필더".equals(fpd.getPosition()) || "수비수".equals(fpd.getPosition()) || 
				"골키퍼".equals(fpd.getPosition())) {
			if(fpd.getBackNumber() >= 0) {
				list.add(new FootballPlayer(++id, fpd.getName(), fpd.getPosition(), fpd.getBackNumber()));
			return list.get(list.size()-1);
			} // Validation Check(유효성 검사)
					}	

		}
		
		return null;
		
	}
	
	public boolean idCheck(int id) {
		for(int i =0; i < list.size(); i++) {
		if(list.get(i).getId() == id) {
			return true;
		}
	
		}
		return false;
		
		
	}
	public void updateFootballPlayer(int id, FootballPlayer player) {
		//id값을 가지고 list를 순회 및 동일한 id를 가진 FootballPlayer의 index를 알아 내야함
		int index = 0;
		for(int i =0; i < list.size(); i++) {
			if(list.get(i).getId() == id) {
				index = i;
			}
					}
		// Validation check
		boolean result = validationFootballPlayer(null);
	}
	
	
		private boolean validationFootballP	layer(FootballPlayerDto fpd) {
			if(fpd.getName().length() >= 2) {
				if("공격수".equals(fpd.getPosition()) || "미드필더".equals(fpd.getPosition()) || "수비수".equals(fpd.getPosition()) || 
						"골키퍼".equals(fpd.getPosition())) {
					if(fpd.getBackNumber() >= 0) {
					
					return true;
					}
				return false;}
			}
		}
		
		private	int indexOf() {
			int index = -1;
			for(int i =0; i < list.size(); i++) {
				if(list.get(i).getId() == id) {
					index = i;
				}
						}
			return index;
		}
		
		private boolean deleteFootballPlayer(int id) {
		int index = indexOf(id);
		if(index != -1) {
			list.remove(index).getName();
		}
			return false;
			
		}
		
		
		
		
		}
	
	
	
