package com.kh.chap04.model.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferDao {
	
	/* 기반 스트림이 input/output 계열일 경우
	 * 보조 스트림도 input/output
	 * 
	 * 기반 스트림이 Reader/Writer 계열일 경우
	 * 보조 스트림도 Reader/Writer
	 * 
	 * BufferedReader
	 * BufferedWriter
	 * 
	 * 속도향상이 목적인 보조스트림
	 * 임시공간을 제공해서 한 번에 입/출력을 진행.
	 * 
	 */
	
	public void outputFile() {
		
		FileWriter fw = null;
		BufferedWriter bw = null;
		
		try {
		fw = new FileWriter("d_buffer.txt");
		bw = new BufferedWriter(fw);
		bw.write("안녕");
		bw.newLine();
		bw.write("압위더젠");
		
		}
		catch(IOException e){
			e.printStackTrace();
		}
		finally {
			// 자원반납은 역순으로 진행
			try {
			bw.close();}
			catch(IOException e) {
				e.printStackTrace();
			}
			try {
				fw.close();}
				catch(IOException e) {
					e.printStackTrace();
				}
			
			
			
			}
			
			
		}
	
	
	public void inputFile() {
		
		try(BufferedReader bfr = new BufferedReader(new FileReader("d_buffer.txt"))){
			
			String str = """
					
					
							""";
			while((str = bfr.readLine()) != null) {
				System.out.println(str);
			}
			
		}
		catch(IOException e) {
			e.printStackTrace();
			
		}
		
		
		
	}
		
		
	}
	

