package com.kh.chap03.view;

import java.time.OffsetDateTime;
import java.util.Scanner;

import com.kh.chap03.Model.vo.Receipt;

public class ReceiptView {
		Receipt r = new Receipt();
	
	public void mainMenu() {
		Scanner sc = new Scanner(System.in);
		
		// 가격, 결제수단, 상점명, 날짜
	

		 
		
		System.out.print("가격이 얼마인가요? > ");
		
	
		// r.setPrice(1); // 메서드 호출부에서 메서드를 호출하면서 넘길 수 있는 것은 오로지 값 뿐.
		int PriceReturn = sc.nextInt();
		r.setPrice(PriceReturn);
		sc.nextLine();
		System.out.print("결제수단은 무엇인가요? > ");
		String PaymentMethod = sc.nextLine();
		r.setPayment(PaymentMethod);
		System.out.print("상점명은 무엇인가요? >");
		String StoreName = sc.next();
		r.setStoreName(StoreName);
	
		System.out.println(r.getPrice() + r.getPayment() + r.getStoreName());
		
		
		
	
		
		
		
		
		//사용자에게 영수증 정보를 받고
		// 입력 받은 정보를 출력해주는 프로그램
		
		
		
		
	}
	

}
