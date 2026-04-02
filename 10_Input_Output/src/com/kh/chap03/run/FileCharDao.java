package com.kh.chap03.run;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class FileCharDao {
	
	
	// 프로그램 > 외부파일
	// 출력
	
	public void outputToFile() {
	// FileWriter : 파일로 데이터를 2byte 단위로 출력하는 스트림
	
	// try with resource 구문
	// try(스트림 객체 생성){	
	// 예외가 발생할 수도 있는 구문;
	// } catch(예외클래스 e){
	//	예외처리 구문,
	//	}
		
	try(FileWriter fw = new FileWriter("c_char.txt")) {
			fw.write("문자 출력 테스트");
			fw.write("\n문자 출력 테스트2");
			fw.write("\n易");
	}
	catch(IOException e) {
		e.printStackTrace();
		
		
	}
		
		
		
	}
	
	
	public void writeDiary() {
		Date now = new Date();
	
		String title = new SimpleDateFormat("yyyy년 MM월 dd일").format(now);
		StringBuilder sb = new StringBuilder();
		
		sb.append(title);
		sb.append(" 오늘의 다이어리.txt");	
	
		// 사용자에게 다이어리 내용을 입력 받아서	
		// 외부파일로 출력
		
		// 내보낼 파일명 : "2026년 03월 30일 오늘의 다이어리.txt"
		
		
		
		try(FileWriter fw = new FileWriter(sb.toString()); 
			Scanner sc = new Scanner(System.in)		
				) {
			
			System.out.println("다이어리를 작성해보세요!!!!!!!!!!: \n");
			String content = sc.next();
			fw.write("오늘의 다이어리 내용"+content);
			
		}
		catch(IOException e) {
			e.printStackTrace();
			
			
		}	
		
		
	}
	
	
	
	
	

}
