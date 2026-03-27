package com.kh.run;

import com.kh.controller.CheckedException;
import com.kh.controller.UncheckedException;

public class Run {

	public static void main(String[] args) {
	// Error > 버그났다.
	// - 시스템 에러 : 컴퓨터 오작동으로 발생하는 에러(심각) > 소스코드로 해결이 안 됨
	// - 컴파일 에러 : 프로그램 실행 전 소스코드 상에서 문법적인 문제로 발생하는 에러(쉬움) > 소스코드 수정하면 해결, 문제부분은 콘솔의 빨간 에러 메시지 읽으면 끝
	// - 런타임 에러 : 프로그램이 실행 되었을 때 발생하는 에러 > 문법적으로는 문제가 없음(컴파일에	문제는 없다), 프로그램이 돌다가 뻑나는 경우 > 사용자가 개발자가 의도하지 않은 동작을 
	//	 수행했을 때 나타날 가능성이 높지만, 방어로직이 없는 해당 부분의 이슈로 인해 발생(개발자가 예외처리해야함)
 	// - 로지컬 에러 : 소스코드 상 문제 없음, 실행했을때 문제 없이 잘 돌아감. but 의도와 다르게 동작
		
		// 예외: 시스템 에러를 제외한 나머지 컴파일, 런타임, 로지컬 에러와 같이 비교적 덜 심각한 애들 그 중에서도 런타임 에러를 의미함.
		// 에러가 발생 시 프로그램이 종료되지 않게 끔 처리 > 예외처리가 필요함
		UncheckedException uke = new UncheckedException();
		CheckedException chke = new CheckedException();
		// uke.divZero();
		// uke.multiCatch();
		uke.orderByCatch();
		
		chke.readString(); 
	}

}
