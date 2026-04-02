package com.kh.chap02.run;

import com.kh.chap02.model.dao.FileByteDao;

public class Run {

	public static void main(String[] args) {
		// IO => Input Output, 입/출력!!!
				// 프로그램 상의 데이터를 외부매체(파일 콘솔 DB 프로세스 등)로 출력하거나
				// 입력장치(마우스, 키보드, 파일)로 입력 받는 과정
				// IO를 진행하고 싶다면 먼저 프로그램하고 외부 매체 간 "통로"를 만들어야함
				
				// -> Stream(스트림), 스트림의 특징 : 단방향, 입력이면 입력, 출력이면 출력
				// 선입선출(FIFO; First In First Out) > 시간 지연 문제가 발생 할 수 있음.
				// 스트림 구분
				// 바이트 스트림 : 1바이트 짜리 데이터가 이동할 수 있는 통로
				//  > 입력(파일명InputStream) / (파일명OutputStream)
				// 문자 스트림 : 2바이트 짜리 데이터가 이동할 수 있는 통로	
				//  > 입력(파일명Reader) / (파일명Writer)
				
				// - 외부메체와 직접적인 연결 여부
				// 기반 스트림 : 외부메체와 직접적인 연결되는 스트림
				// 보조 스트림 : 기반 스트림의 성능을 향상시키기 위한 용도로 사용하는 스트림
				// -> 단독사용 불가능(반드시 기반 스트림이 존재해야함)
				// -> 속도 향상, 자료형에 맞춰서 변환, 객체 단위로 입출력, 바이트 <==> 문자
		
		
		FileByteDao fbd = new FileByteDao();
		// fbd.outputToFile();
		fbd.inPutFromFile();		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
