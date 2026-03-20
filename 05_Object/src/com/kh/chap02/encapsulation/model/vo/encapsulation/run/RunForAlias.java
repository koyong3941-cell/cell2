	package com.kh.chap02.encapsulation.model.vo.encapsulation.run;
	
	import java.util.Scanner;
	import com.kh.chap02.encapsulation.model.vo.ForAlias;
	
	public class RunForAlias {
		Scanner sc = new Scanner(System.in);
		ForAlias fa = new ForAlias();
			
		public void aliasMaker(){
			
		System.out.print(fa.getWelcomeMessage());
			sc.next();
		
		System.out.println(fa.getMessage()); 
		
		}
		public static void main(String[] args) {
			RunForAlias rfa = new RunForAlias();
			rfa.aliasMaker();
			rfa.sc.close();
		}
	}	