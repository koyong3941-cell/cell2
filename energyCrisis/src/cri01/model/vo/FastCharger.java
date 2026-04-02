package cri01.model.vo;

public class FastCharger extends Charger {
private boolean isDualCharge; // 동시충전 여부

	
	
	public FastCharger(String stationName, Integer sid, Integer cid, String chargerType, boolean isDualCharge) {
	super(stationName, sid, cid, chargerType);
	this.isDualCharge = isDualCharge;
}

	public boolean isDualCharge() {
		return isDualCharge;
	}
	
	public void setDualCharge(boolean isDualCharge) {
		this.isDualCharge = isDualCharge;
	}
	
	@Override
	public String finalInfo() {
		String dualChargeYN = super.finalInfo();
		if(isDualCharge) {return dualChargeYN + "동시충전 여부: 가능";
		}
		else {return dualChargeYN + "동시충전 여부: 불가능";}
		// return dualChargeYN + isDualCharge;
	}
		
		
	
}
