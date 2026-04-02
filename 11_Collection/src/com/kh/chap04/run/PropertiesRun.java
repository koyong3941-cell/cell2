package com.kh.chap04.run;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import com.kh.chap04.model.vo.Sandwich;

public class PropertiesRun {

	
	public static void main(String[] args){
		// 파일은 파일인데 확장자가 .properties
		// 변경하지 않는 설정 정보
		// 해당 프로그램이 기본적으로 가져야할 정보들을 담는 용도로 많이 사용
		
		Properties prop = new Properties(); // 상속의 잘못된 예시
		
		prop.setProperty("","");
		
		// prop.put("", new Sandwich("test", "test"));

		try {
		prop.store(new FileOutputStream("test.properties"), "쓰고 싶은거");
		}
		catch(IOException e) {e.printStackTrace();
			
			
		}
		
		
	}
	
	
	
}
