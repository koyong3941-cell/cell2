package com.kh.chap01.abstraction.view;

import java.util.Scanner;

import com.kh.chap01.abstraction.Model.vo.Puppy;

public class PuppyCare {
	// 사용자에게 강아지의 정보를 입력받아서 입력받은 강아지의 정보를 출력하고 강아지와 함께 놀아줄 수 있는 프로그램
	
	public void runnin(){
		
		Scanner sc = new Scanner(System.in);
		Puppy puppy = new Puppy();
		
		System.out.print("🐶 강아지 다마고치 🐶 강아지의 이름을 설정해주세요:");		
		puppy.name =sc.nextLine();

		System.out.println(puppy.name + " 이름으로 설정 되었습니다.");				
		
		System.out.print(puppy.name+"의 종을 설정해주세요: " );
		puppy.species =sc.next();
	
		System.out.println(puppy.species + " 종으로 설정 되었습니다.");
		
		System.out.print(puppy.name+"의 무게(Kg)를 설정해주세요: " );
		puppy.weight =sc.nextInt();

		System.out.println(puppy.weight + " 종으로 설정 되었습니다.");
		
			while(true) {
				System.out.println("❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️");
				System.out.println(puppy.name + "의 정보");
				System.out.println("종 : "+ puppy.species);
				System.out.println(puppy.name+"의 무게 :" + puppy.weight + " Kg");
				System.out.println("❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️");
				System.out.println("메뉴를 선택해주세요.");
				if(puppy.weight > 10) {System.out.println("운동을 추천드립니다.");}
				System.out.print("1. 짖기/2.앉기/3.프로그램 종료>");
					int menuNo = sc.nextInt();
					sc.nextLine(); // 개행문자의 입력 버퍼 지우기
				switch(menuNo) {
				case 1: puppy.bark(); break;
				case 2 : puppy.sit(); break;
				case 3 : return;
				default : System.out.println("메뉴를 다시 선택해주세요.");
				break;
				}
				
				
			
			}
		
			
		
	}
}
