package com.kh.chapter05.run;

import com.kh.chapter05.model.service.SoupFilter;
import com.kh.chapter05.model.service.TunaFilter;
import com.kh.chapter05.model.vo.Soup;

public class Run {
	
	public static void main(String[] args) {
		
		
		Soup[] soup = {
			new Soup ("김치찌개","돼지고기",5000),
			new Soup ("순두부김치찌개", "순두부",7000),
			new Soup ("쭈꾸미김치찌개", "쭈꾸미",12000),
			new Soup ("참치김치찌개", "참치",9000),
			new Soup ("꽁치김치찌개", "순두부",10000),
			new Soup ("종합김치찌개", "돼지, 순두부, 쭈꾸미, 참치, 꽁치",15000),		
		};
		
	/*	SoupFilter filter = new TunaFilter();
		
			for(Soup s : soup) {
				if (filter.test(s)) {
					System.out.println(s.getName());
				}
			}
			ExpensiveFilter ef = new ExpensiveFilter();
			for(Soup s : soup) {
				if (ef.test(s)) {
					System.out.println(s.getName());
				}
			} 
			// 익명 클래스
			SoupFilter cheapFilter = new SoupFilter() {
				@Override
				public boolean test(Soup s) {
					return s.getPrice() < 10000;
				}
			};
			for(Soup s : soup) {
				if (cheapFilter.test(s)) {
					System.out.println(s.getName());
				}
			}
			
			SoupFilter shortFilter = new SoupFilter() {
				@Override
				public boolean test(Soup s) {
					return s.getName().length() < 5;
				}
			};
			for(Soup s : soup) {
				if (shortFilter.test(s)) {
					System.out.println(s.getName());
				}
			} */
		
			// 1단계 익명 클래스
			SoupFilter chiFilter = new SoupFilter() {
				@Override
				public boolean test(Soup s) {
					return s.getName().contains("치");
				}
			};
			for(Soup s : soup) {
				if (chiFilter.test(s)) {
					System.out.println("재료에 '치'가 들어간 찌개"+ s.getName());
				}
			} 
			// 2단계 익명 클래스, 인터페이스명/애노테이션/접근제한자/반환형/메소드명 날리기
			// (매개변수) -> {실행문}
			SoupFilter chiFilter2 = (Soup s) -> {
				
					return s.getName().contains("치");
			};
			for(Soup s : soup) {
				if (chiFilter2.test(s)) {
					System.out.println("재료에 '치'가 들어간 찌개 익명클래스2단계"+ s.getName());
				}
			}
			// 3단계 익명 클래스, 매개변수 자료형 날리기 > 컴파일러가 타입을 추론함
			SoupFilter chiFilter3 = s -> {
				
				return s.getName().contains("치");
			};
			for(Soup s : soup) {
				if (chiFilter3.test(s)) {
					System.out.println("재료에 '치'가 들어간 찌개 익명클래스 3단계"+ s.getName());
				}
			}
			// 4단계 익명 클래스
			SoupFilter chiFilter4 = s -> s.getMainMenu().contains("치");
			for(Soup s : soup) {
				if (chiFilter4.test(s)) {
					System.out.println("재료에 '치'가 들어간 찌개 익명클래스 4단계"+ s.getName());
				}
			}
		// SoupFilter sf = new SoupFilter();
		// 인터페이스는 해야할 일만 적어놓은 설계도라서 반드시 인터페이스를 구현한 클래스가 필요함	
		
		// if*클라이언트 요구사항 : 재료에 참치가 들어가는 김치찌개를 골라줘 + 10000원 넘는
		// 클래스를 따로 구현하지 않고 쓰는 자리에서 바로 구현하는 방법 = 익명 클래스

	}
}
