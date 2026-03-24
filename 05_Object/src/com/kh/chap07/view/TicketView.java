package com.kh.chap07.view;

import java.util.Scanner;

import com.kh.chap07.controller.TicketController;
import com.kh.chap07.model.vo.Ticket;

public class TicketView {
	private TicketController tc = new TicketController();
	private Scanner sc = new Scanner(System.in);
	// 메인메뉴 출력 메서드	
	public void mainMenu() {
		// 두가지 기능 구현
		// 1. 티켓 추가하기
		// 2. 추가된 티켓 발급해주기
		while(true) {
		System.out.println("티켓 발권 서비스 입니다");
		System.out.println("원하시는 메뉴를 선택해주세요");
		System.out.println("0. 티켓 전체 조회하기");
		System.out.println("1. 티켓 추가하기");
		System.out.println("2. 티켓 발급하기");
		System.out.println("3. 프로그램 종료");
		System.out.print("원하시는 메뉴를 선택해주세요 >");
		int menuNo = sc.nextInt();
		sc.nextLine();	
		System.out.println(menuNo);
		
		switch(menuNo) {
		case 0 : findAll(); break;
		case 1 : saveView(); break;	
		case 2 : printTicket(); break;
		case 3 : System.out.println("시스템을 종료합니다."); sc.close(); return;
		
		
		default : System.out.println("없는 메뉴를 선택하셨습니다.");
		}
	}
}
	// 티켓을 추가할 수 있는 화면을 출력해주는 기능
	private void saveView() {
		System.out.print("티켓 가격을 입력해주세요 > ");
		int price = sc.nextInt();
		sc.nextLine();
		System.out.print("기내식을 입력해주세요 >");
		String meal = sc.nextLine();
		System.out.print("좌석 번호를 입력해주세요 >");
		String seatNumber = sc.nextLine();
		System.out.print("서비스를 입력해주세요 >");
		String service = sc.nextLine();
		
		Ticket ticket = new Ticket(meal, service, seatNumber, price);	
		System.out.println(ticket.info());
		
		int result = tc.saveTicket(ticket);
		// 객체에서 다른 객체로 값을 옮길때는 메서드를 호출해서 넘겨주자
		if(result == 1) {
		System.out.println("티켓 등록 성공!");}
		else{
		System.out.println("티켓 등록 실패...");}
	}
	private void printTicket() {
	
		
		Ticket ticket = tc.printTicket();
		
		if(ticket != null) {System.out.print(ticket.info());}
		else { System.out.println("티켓이 하나도 존재하지 않습니다.");}
	}
	private	void findAll() {
		
		Ticket[] tickets = tc.findAll();
		for(int i =0; i < tickets.length; i++) {
		if(tickets[i] != null) {
		System.out.println(tickets[i].info());
		}
		}
	
	}
	
}
 