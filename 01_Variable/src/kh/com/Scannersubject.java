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
	
						    if(studentsCounts==0) { // 예외 케이스 1 학생이 0인 케이스 방어 로직 
								System.out.println("학생 수 0 설정은 불가능합니다.");
								    }
	
						    else if (candyCounts>=studentsCounts) { // 정상 케이스
						    String result = "%d개 지급이 가능합니다".formatted(candyCounts/studentsCounts);
					        System.out.println(result); }
						    
							else {  // 예외 케이스 2 사탕이 학생 수 보다 부족할때 방어 로직
							System.out.println("사탕을 나눠주기에는 사탕의 총 개수가 부족합니다."); 
								    							}
								}
					
						
				public static void main (String[] args) {
					candySplit();
					
				}
				
		}
		
		
		
