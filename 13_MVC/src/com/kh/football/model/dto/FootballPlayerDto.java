package com.kh.football.model.dto;




// DTO - DATA TRANSFET OBJECT : 값 전달 오브젝트 > 데이터를 옮겨담을 용도로 만드는 클래스
// DTO 값의 전송을 목적 / VO는 값을 담는 목적
// DTO setter 존재 가능 / VO는 setter x(불변)
// 코드 안 넣음 / vo는 equals(), hashCode() 비즈니스 로직 넣음
// 필드를 public으로 가는 경우도 있음	/ vo는 상수형으로 작업(비즈니스 로직 작업 생각하면 편할듯)

public class FootballPlayerDto {
	private String name;
	private String position;
	private int backNumber	;
	
	public FootballPlayerDto() {
	}
	
	
	public FootballPlayerDto(String name, String position, int backNumber) {
		super();
		this.name = name;
		this.position = position;
		this.backNumber = backNumber;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getPosition() {
		return position;
	}


	public void setPosition(String position) {
		this.position = position;
	}


	public int getBackNumber() {
		return backNumber;
	}


	public void setBackNumber(int backNumber) {
		this.backNumber = backNumber;
	}

	
	
	
	
}
