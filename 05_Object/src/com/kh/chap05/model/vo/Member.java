package com.kh.chap05.model.vo; // Value Object

public class Member {
	// 웹 사이트 회원의 정보를 어딘가에 저장해두어야 한다.
	// [필드부]
	// 아이디, 비밀번호, 닉네임
	//
	private String userId;
	private String userPwd;
	private String nickName;
	
	// [생성자부]
	// 생성자(constructor) : 객체 생성 시 초기화를 담당하는 특수한 구성요소
	// 생성자의 두가지 역할 
	// -- 기술적인 관점 : 객체가 생성될 때 어떤 상태로 시작을 해야 하는가?
	// -- 개념적인 관점 : 객체가 생성될 거면 처음부터 유효한 상태여야 하지 않는가? 
	 /* public Member(String userId, String userPwd, String nickName) {
		this.userId = userId;
		this.userPwd = userPwd;
		this.nickName = nickName; }*/
	// [표현법]
	// 접근제한자+ 클래스식별자(){해당 생성자를 통해서 객체를 생성 시 실행하고자 하는 코드;}
	// 기본 생성자(매개변수가 존재하지 않는 상태의 생성자)
	// 클래스 내부에 생성자가 하나도 없을 시 기본생성자를 자동으로 만들어줌.
	/* public Member() {} */
	// 객체를 생성할 목적으로 (메모리 값을 초기화) 호출해서 사용
	// 	1. 반드시 생성자의 이름을 클래스의 이름과 동일하게 작성해야 함
	// 	2. 반환형이 존재해선 안 됨.
	//  3. 매개변수를 포함해 명시적으로 만들 경우 기본생성자를 만들어주지 않음. but legacy 코드 상에서 기본생성자 생성이 필요한 경우가 있음
	//  4. 생성자는 동일한 이름으로 매개변수를 다르게해서 만들 수 있지만 매개변수가 중복되면 안 됨.( = 생성자 오버로딩)
		
		public Member() { // 기본 생성자 호출
			System.out.println("기본생성자 호출");
		}
		
		public Member(String userId) {
			this.userId = userId;
		}
		
		public Member(String userId, String userPwd) {
			this.userId = userId;
			this.userPwd = userPwd;
		}
		
		public Member(String userId, String userPwd, String nickName) {
			this.userId = userId;
			this.userPwd = userPwd;
			this.nickName = nickName;
		}
		
	
	
	

	// [메소드부]
	// getter / setter / info()만들기 시작
	public String info() { 
		return "아이디 : "+userId + ", 비밀번호 : "+userPwd + ", 닉네임 : "+ nickName;
	}
		
	public String getUserId() {
		return userId;
	}
	public void setUserID(String userId) {
		this.userId = userId;
	}
	public String getUserPwd() {
		return userPwd;
	}
	public void setUserPwd(String userPwd) {
		this.userPwd = userPwd;
	}
	public String getNickName() {
		return nickName;
	}
	public void setNickName(String nickName) {
		this.nickName = nickName;
	}
	
	
}