package com.kh.chap02.encapsulation.model.vo.encapsulation.run;

import java.util.Scanner;

import com.kh.chap02.encapsulation.model.vo.AutoSellingMachine;

public class Run {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		AutoSellingMachine asm = new AutoSellingMachine();
		AutoSellingMachine asm2 = new AutoSellingMachine();
		AutoSellingMachine asm3 = new AutoSellingMachine();
		// 변수 공간에 대입될 수 있는 값은 딱 9가지(null 제외)
		// boolean, char, byte, short, int, long, float, double 리터럴값 *주소값 == 객체 
				
		System.out.print("금액을 투입해 주세요: ");
		
		asm.setGoodsName("좀비콜라");
		asm2.setGoodsName("쿼카콜라");
		asm3.setGoodsName("폐사콜라");
		
		asm.setGoodsPrice(1000);
		asm2.setGoodsPrice(1200);
		asm3.setGoodsPrice(1400);
		asm.setGoodsCurrentCount(15);
		String vendingResult = "1번 상품: %s 가격: %d\n2번 상품: %s 가격: %d".formatted(asm.getGoodsName(),asm.getGoodsPrice(), asm2.getGoodsName(), asm2	.getGoodsPrice() 
				);
		sc.nextLine();
		asm.checkAmount();
		
		System.out.println(vendingResult);
		asm.checkAmount();
		
		
	}

}
