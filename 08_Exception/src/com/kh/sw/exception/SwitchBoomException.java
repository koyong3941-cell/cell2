package com.kh.sw.exception;

/**
 *  이 예외 클래스는 RuntimeException 상속을 받아 구현되었으며 폭발이 일어났을때의 예외를 발생시키기 위해 구현되었음, 제작자 : 누구누구, 개발-브라보 Squad
 */
public class SwitchBoomException extends RuntimeException{

	
	public SwitchBoomException(String msg) {
		super(msg); 
	}
	
	public SwitchBoomException() {
		super();
	}
	
	

}
