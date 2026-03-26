package com.kh.chapter04.run;

import java.util.Scanner;

import com.kh.chapter04.model.service.CookingSkill;
import com.kh.chapter04.model.service.HitTheBop;
import com.kh.chapter04.model.service.HongKongHouse;

public class Run {
	public static void main(String[] args) {
			// 기능에 대한 설계
		Scanner sc = new Scanner(System.in);
		// 덮밥 주문 가정
		
		System.out.println("덮밥 주문 서비스에 오신 것을 환영합니다. 주문하실 덮밥 브랜드를 선택해주세요.\n1. 청킹미미\n2. 힛또밥");
		System.out.print("메뉴를 입력해주세요: ");
		
		int menuNo = sc.nextInt();
		CookingSkill cs = null;
		switch(menuNo){
			case 1 : cs = new HongKongHouse();
			case 2 : cs = new HitTheBop();
		}
		cs.makeDopbap();
		
		

	}
		}
