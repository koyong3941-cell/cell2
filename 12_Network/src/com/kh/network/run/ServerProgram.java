package com.kh.network.run;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServerProgram {
	
	public static void main(String[] args) {
		
	/* 통신을 하기 위해서는 서버와 클라이언트 연결이 필요함
	 * 2개의 클래스 필요
	 * 
	 * ServerSocket
	 * - 포트번호와 연결(Bind)해서 외부의 연결요청을 기다리다가 요청이 들어오면 수락하는 용도
	 * - 수락하는 순간 서버의 Socket이라는 객체 생성 
	 * 	
	 * Socket
	 * - Process 간의 통신을 담당
	 * - Socket 객체를 이용해서 통신을 위한 기반스트림 InputStream / OutputStream 제공 받음
	 * - 기반스트림만으로는 한글 전송에 제약이 있어서 보조 스트림 사용
	 * 
	 * ☆ 소켓 통신용 서버측 프로그램 작성 절차
	 *  1. 포트번호 지정 *1025 이후 포트 넘버 지정
	 * 	2. ServerSocket 객체 생성 > 매개변수 생성자 호출 시 포트번호로 인자 전달(포트결합)
	 *  3. 대기 상태
	 *  4. 클라이언트가 연결 요청을 하면 수락 후 통신 가능한 Socket 객체를 반환받음.
	 *  5. Socket 객체를 이용해 입/출력용 스트림 열어주기
	 *  6. 보조 스트림을 사용해서 성능 개선
	 *  7. 클라이언트와 서버 간 데이터를 주고받는 코드 작성
	 *  8. 자원반납 처리
	 *  
	 *  서버 측 프로그램
	 *  // 필요한 변수 선언
	 *  Scanner sc = new s
	*/
		Scanner sc = new Scanner(System.in);
		// 자원 반납을 위해 미리 참조변수 선언하고 null값으로 초기화
		ServerSocket server = null;
		PrintWriter pw = null;
		BufferedReader br = null;
		// 1. 포트번호 지정 *1025 이후 포트 넘버 지정 
		int portNumber = 1235;
		// 2. ServerSocket 객체 생성 > 매개변수 생성자 호출 시 포트번호로 인자 전달(포트결합)
		
		
		
		try {
			server = new ServerSocket(portNumber);
			// 3. 대기 상태
			System.out.println("클라이언트의 요청을 기다리고 있습니다.");
			// 4. 클라이언트가 연결 요청을 하면 수락 후 통신 가능한 Socket 객체를 반환받음.
			Socket socket = server.accept();
			
			System.out.println("클라이언트와 연결 성공.");
			
			// 5. Socket 객체를 이용해 입/출력용 스트림 열어주기
			// 6. 보조 스트림을 사용해서 성능 개선
			br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			// socket 객체가 제공해주는 입력용 기반 스트림 > InputStreamReader > 1 Byte
			// InputStreamReader 바이트스트림과 문자 스트림을 호환해줄 보조 스트림
			// 속도향상, 한글 전달을 위한 입력용 보조스트림 > BufferedReader > 2 byte
			
			// 출력용 스트림
			pw = new PrintWriter(socket.getOutputStream());
			// PrintWriter는 2Byte짜리 문자용이지만 1Byte짜리도 호환이 됨
			
			// 7. 데이터 주고받기
			while(true) {
				// 7_1) 입력 받기
				String message = br.readLine();
				if(message.equals(null)) {
					break;					
				}
				System.out.println("클라이언트로 받은 메세지" + message);
				// 7_2) 출력하기
				System.out.println("클라이언트에게 전송할 메시지 >");
				String sendMessage = sc.nextLine();
				pw.println(sendMessage);
				
				// 스트림에 있는 데이터를 강제로 내보내기 위해
				pw.flush();
				
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			pw.close();
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				try {
					server.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				
		}

		
	}
	

}
