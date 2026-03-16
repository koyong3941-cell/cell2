package kh.com;

import java.util.Scanner;

public class Scannersubject {

		public static void candySplit() {

				Scanner sc = new Scanner(System.in);
					
		
			    	System.out.print("학생 수 ※ 사탕을 받을 학생의 수를 입력해주세요: ");
			        
				        int studentsCounts = sc.nextInt();
				        sc.nextLine();
				        
				    System.out.print("사탕 수 ※ 학생에게 나눠 줄 사탕 수를 입력해주세요: "); 
				        
				    	int candyCounts = sc.nextInt();
				    	sc.nextLine();
				        	
				    	
				    if (candyCounts>=studentsCounts) {
				    String result = "%d개".formatted(candyCounts/studentsCounts);
			        System.out.println(result); }
					else {
					    	String result = "사탕을 나눠주기에는 사탕의 총 개수가 부족합니다.";
					    	System.out.println(result); 
				    							}
				}
		
		public static void main (String[] args) {
			candySplit();
			
		}
		
}



