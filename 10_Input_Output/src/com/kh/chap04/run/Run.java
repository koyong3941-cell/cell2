package com.kh.chap04.run;

import com.kh.chap04.model.dao.BufferDao;
import com.kh.chap04.model.dao.ObjectDao;

public class Run {

	public static void main(String[] args) {
		BufferDao bfd = new BufferDao();
		ObjectDao obj = new ObjectDao();
		
		// bfd.outputFile();
		// bfd.inputFile();
		obj.outputFile();
		obj.iutputFile();
	}

}
