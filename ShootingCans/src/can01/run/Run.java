package can01.run;

import java.util.InputMismatchException;

import can01.control.VendingMachineControl;

public class Run {
	
	public static void main(String[] args) {
		VendingMachineControl vmc = new VendingMachineControl(); 	
		
		try{vmc.start();}
		catch(InputMismatchException e) {
			System.out.println("비정상적인 접근시도 감지, 터미널 폐쇄 절차 시작.");
			
		}
	catch(Exception e) {
		System.out.println("비정상적인 접근시도 감지, 장비 자동 판매 및 여압 시스템 폐쇄");
		System.out.println("핵 자폭 절차를 가동합니다. 반경 0.5 클릭 내의 인원은 10초 안에 범위 밖으로 대피해주십시오.");
		}
	finally {
		System.out.println("터미널 종료");
	}
		
		
		
	}
}
