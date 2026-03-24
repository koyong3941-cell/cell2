package com.kh.chap07.service;

import com.kh.chap07.model.vo.Ticket;

public class TicketService {

	private Ticket[] tickets = new Ticket[3];
	
	// 사용하는 기술에 따라 돌려주는 값이 달라짐
	// 1. 정수값 0/1
	// 2. 주소값
	
	public int saveTicket(Ticket ticket) {
		for(int i =0; i < tickets.length; i++) {
		if (tickets[i]==null) {tickets[i] = ticket	;
		return 1;
		 }
		}
		return 0;
	}
		// 1. 티켓 개수 확인
		// 2. 티켓 개수가 2 이하라면 등록 및 카운트 +1
	
		/* if(firstTicket == null) {
			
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
	} */
	
	public Ticket printTicket() {
		for(int i = 0; i < tickets.length; i++) {
		if(tickets[i] != null) {
			Ticket ticket = tickets[i];
			tickets[i] = null;
			return ticket;
		}
		}
	return null; }

	public Ticket[] findAll() {
		return tickets;
		
		
	}
	
	
}