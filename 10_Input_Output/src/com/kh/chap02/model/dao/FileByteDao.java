package com.kh.chap02.model.dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

// VO(Value Object)
// DAO(Data Access Object)
// 데이터가 보관되어 있는 공간에 직접 접근해서 입/출력하는 메소드를 구현해줌.

public class FileByteDao {
	// 파일에 프로그램에서 만들어진 데이터를 출력(ByteStream 사용)
	
	public void outputToFile() {
			FileOutputStream fos = null;
		// 출력 : 프로그램 내의 데이터를 밖으로 내보내는 역할을 하겠다. 프로그램 > 외부
		
		// FileOutputStream
		// 1. FileOutputStream 객체 생성.
		
		
		try {
		fos = new FileOutputStream("a_byte.txt", true);
		// 생성자 호출 시 파일명을 전달, 존재하지 않는 파일명일 경우 해당 파일을 생성하며 스트림 생성
		// 스트림을 통해 데이터를 출력 : write() 호출	
		// 생성자 호출 시 두번째 파라미터로 true 넣으면 이어쓰기 가능
		
		fos.write(97);
		fos.write(98);
		fos.write(99);

		fos.write('윤');
		fos.write('성');
		fos.write('현');
		// 바이트스트림으로는 한국/일본/중국어 안 됨, 문자 스트림을 사용해야 함
		// 스트림의 사용이 끝났을 때 반드시 해줘야 하는 약속:
		// 코드상 사용이 전부 종료되었다면 반드시 자원반납을 해주어야 함.	자원반납
		
	
		
		
		}
		 catch(FileNotFoundException e) {	
			e.printStackTrace();}
			catch(IOException e) {
				e.printStackTrace();	
		}
	
	try{
		if(fos!=null) {fos.close();
		}
		
		}
	
	catch(IOException e) {
		
		e.printStackTrace();
	}
		
	}
	
	// 프로그램 <== 외부매체 (파일)
	// 입력 : 프로그램으로 부터 데이터를 가지고 오겠다.
	// FileInputStream : 파일로부터 데이터를 가져와서 입력 받을 건데, 1Byte 단위로 입력 받겠다.
	public void inPutFromFile() {
		
		FileInputStream fis = null;
		
		
		try {
		fis = new FileInputStream("a_byte.txt");
			// 2. 데이터를 입력 받기
			// read() 호출 => 1Byte 단위로 읽음
			/* 
			System.out.println((char)fis.read());
			System.out.println((char)fis.read());
			System.out.println((char)fis.read());
			System.out.println((char)fis.read());
			System.out.println((char)fis.read());
			System.out.println((char)fis.read()); */
		
		int value = 0;
		
		while((value =fis.read())!= -1) {
			System.out.println((char)value);	
		}
		
		
		
		
		

		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
			fis.close();
			} catch(IOException e) {
				e.printStackTrace();
			}
		}
		
		
		
		
		
		
		
	}

	
	

}
