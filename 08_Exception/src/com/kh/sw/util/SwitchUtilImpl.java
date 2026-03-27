package com.kh.sw.util;

import com.kh.sw.exception.SwitchBoomException;
import com.kh.sw.model.vo.Switch;

public class SwitchUtilImpl implements SwitchUtil {

	@Override
	public boolean toggle(Switch s) {
		bomb();
		s.setOn(!s.isOn());
		 // 돌려주기 전에 반전해야함
		return s.isOn();
	}
	
	/**
	 *  이 메소드는 스위치를 눌렀을때 폭발 확률을 계산하는 메소드의 예외를 발생시키기 위해 구현되었음, 제작자 : 윤성현 책임, 개발 1팀 Squad
	 */
	private void bomb() {
		// 90프로 확률로 문제 없음
		// 10프로 확률로 문제 있음
		
		int rand = (int)(Math.random()*100+1);
		if(rand <= 45) { throw new SwitchBoomException("스위치가 폭발해버렸습니다."); // 개발자가 직접 예외 발생시키는 구문
		}
		
		
	}
	

}
