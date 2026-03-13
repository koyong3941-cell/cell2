package com.kh.first; 

public class MyFirstClass {
	
	private String A = "default"; //외부데이터 제어, 제품명
	private int B = 100; // 가격
	private char C; // 소비자 선호도 등급
	private char D;
	private char E;
	
		public String getA() { // A값 외부로 전달(return)
			return A;
		}
		public void setA(String a) { // A 값 내부로 전달
			this.A = a;
			/* System.out.println(a);*/ // 객체 세팅 값 테스트
		}
		
		public int getB() { // B값 외부로 전달(return)
			return B;
		}
		public void setB(int b) { // B값 내부로 전달
			this.B = b;
			/* System.out.println(b); */ // 객체 세팅 값 테스트
		}
		
		public char getC() {
			return C;
		}
		
		public void setC(char c) {
			this.C = c;
		}
		public char getD() {
			return D;
		}
		public void setD(char d) {
			this.D = d;
		}
		public char getE() {
			return E;
		}
		public void setE(char e) {
			this.E = e;
		}		
			
		
		}


