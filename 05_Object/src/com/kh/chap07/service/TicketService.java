package com.kh.chap07.service;

import com.kh.chap07.model.vo.Ticket;

public class TicketService {

	private Ticket firstTicket;
	private Ticket secondTicket;
	private Ticket thirdTicket;
	
	// 사용하는 기술에 따라 돌려주는 값이 달라짐
	// 1. 정수값 0/1
	// 2. 주소값
	
	public int saveTicket(Ticket ticket) {
		// 1. 티켓 개수 확인
		// 2. 티켓 개수가 2 이하라면 등록 및 카운트 +1
	
		if(firstTicket == null) {
			
			this.firstTicket = ticket;
			return 1;
		}
		else if (secondTicket == null) {
			
			this.secondTicket = ticket;
			return 1;
		}
		else if (thirdTicket == null) {
			
			this.thirdTicket = ticket;
			return 1;	
		}
		return 0;
	}
	
	public Ticket printTicket() {
		// 뷰로부터 시작된 요청이 컨트롤러를 걸쳐 도착
		// 1. 티켓 발급 유무 확인 후
		// 2. 티켓의 주소값 반환
		// 3. 주소값을 담을 필드 비워주기
		// 퍼스트 티켓 유무 확인
		if(firstTicket != null) {
			Ticket ticket = firstTicket;
			firstTicket = null;
			return ticket;	
		} else if(secondTicket != null) {
			Ticket ticket = secondTicket;
			secondTicket = null;
			return ticket;	
		} else if(thirdTicket != null) {
			Ticket ticket = thirdTicket;
			thirdTicket = null;
			return ticket;
		}
	 return null;} 
	
	
	
}
