package com.kh.chap07.controller;

import com.kh.chap07.model.vo.Ticket;
import com.kh.chap07.service.TicketService;

public class TicketController {
private TicketService ts = new TicketService();
	
	public int saveTicket(Ticket ticket) {

			return ts.saveTicket(ticket);	
	
	// 성공 실패여부 출력	
	}
	
	public Ticket printTicket() {
		Ticket ticket = ts.printTicket();
		return ticket;
	
}
	public Ticket[] findAll() {
		Ticket[] tickets = ts.findAll();
		return tickets;
	}
	
}
