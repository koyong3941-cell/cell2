package com.kh.chap06.run;

import com.kh.chap06.controller.OverloadingController;

public class Run {
	// 메소드 > 특정 객체가 수행 할 수 있는 기능 단위
	// 소프트웨어로 현실세계의 문제를 해결하기 위함 > 웹 개발자
	// 한국 == 자바공화국.(java를 너무 오래 씀)
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* MethodController result = new MethodController();
		System.out.println(result);
	
	
	 	int e = result.method4(1);
	 	System.out.println(e); */
		
		OverloadingController oc = new OverloadingController();
		
		// 정적 바인딩(static Binding)
		oc.method();
		oc.method(15);
		oc.method("");
		oc.method(4, 5);
		oc.method(4, "");
		oc.method(4,5,6);
} 
}
