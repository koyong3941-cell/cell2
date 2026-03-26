package com.kh.chapter05.run;

import com.kh.chapter05.model.service.SoupFilter;
import com.kh.chapter05.model.vo.Soup;

public class ExpensiveFilter implements SoupFilter {
	
	public boolean test(Soup s) {
		return  s.getPrice() >= 10000;
		
	}

}
