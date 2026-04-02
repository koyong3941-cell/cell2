package com.kh.network.run;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class Run {
	
	public static void main(String[] args) {
		
		/* 네트워크(Network) 통신 가능한 두 대 이상의 장치들을 물리적 또는 논리적으로 연결한 환경
		 * 
		 * 네트워크의 목적 : 데이터 전송
		 * 통신이 가능한 장치 == Host라고 통칭	*라우터 = 가정용라우터(공유기)
		 * 종단간의 실제 통신 장치는 EndPoint라고 표현
		 * IP(인터넷 프로토콜) 주소 / MAC(Media Access Controller) 주소
		 * MAC : NIC(랜카드)의 고유번호
		 * IP Address : Internet 상에서 각 Host들을 구별 할 수 있는 임의적 주소
		 * Port Number : Host 내부에서 작동하는 내부 번호
		 * 
		 * * IP와 Port는 용도에 따라 변할 수 있는 유동적인 값
		 * 	단 값을 변경할 때 IP주소는 같은 네트워크 범위 안에서, Port 번호는 컴퓨터
		 *  내부에서 중복이 발생되어선 안 됨, 충돌이 일어남
		 * 
		 * 
		 * 
		 *  DHCP(Dynamic Host Configuration Protocol)
		 * - Server와 Clinet
		 * 
		 *  Server : Client(사용자)에게 서비스를 제공해주는 물리적인 컴퓨터 또는 
		 *  		 프로그램, 즉 Client의 요청에 대한 응답을 제공해주는 서비스 제공자
		 *  Client : Server에게 서비스를 요청하는 물리적인 컴퓨터 또는 프로그램 > 서비스를 받는 고객
		 *  			> 서버는 자기 혼자 응답을 보낼 수 없음. 클라이언트의 요청이 들어와야만 응답을 보내줄 수 있음 > 클라이언트 서버에 요청을 보내기위해
		 *  			  서버의 IP주소와 Port 번호를 알아야 함.
		 * 
		 *  InetAddress : 네트워크 정보를 확인할 수 있는 클래스
		 * 
		 * 
		 * 
		 * 
		 * 
		 */
			
			try {
				InetAddress localHost = InetAddress.getLocalHost();
				// localHost : 현재 프로그램을 동작시킨 장치를 의미
				System.out.println(localHost);
				System.out.println(localHost.getHostName());
				System.out.println(localHost.getHostAddress());
				InetAddress googleHost = InetAddress.getByName("www.google.com");
				System.out.println(googleHost);
				// ping ip가 다른 이유 : 서버는 분산 구조로 이루어져 있음
				
				/* Client - Server Model 
				 * 현재 구동중인 서버가 존재한다면 클라이언트는 언제든 서버로 요청을 보낼 수 있음
				 * > 서버는 무조건 응답 결과를 돌려 주어야함 
				 *  요청(request) 과 응답(response)으로 프로그램이 동작(통신)함
				 *  웹 통신 방식 : HTTPS(Hyper Text Transfer Protocol Secure)
				 * 클라이언트가 서버에 요청을 보내면 서버 단에서는 html 정보(뼈대, 이미지)를 보내주어야 함
				 * 자바만 가지고 클라이언트와 서버의 간단한 통신하는 프로그램 구현
				 * 
				 * 소켓(Socket) : 
				 * Process(프로그램이 메모리에 적재된 상태)간의 통신을 담당
				 * 
				 */
				
			} catch (UnknownHostException e) {
				e.printStackTrace();
			}
		
			//도메인 이름을 이용해 서버 컴퓨터와 관련된 정보를 얻어낼 수 있음
			// Domain name : 사용자가 서비스 이용 시 IP 주소를 외우기 어려우니 외우기 쉬운
			// 구조로 사용자에게 제공하는 이름
			
			
			
		
	}

}
