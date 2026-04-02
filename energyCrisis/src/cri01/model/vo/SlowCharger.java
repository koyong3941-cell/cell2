package cri01.model.vo;

public class SlowCharger extends Charger {
private boolean isLocal; // 로컬 충전기 여부

	public SlowCharger(String stationName, Integer sid, Integer cid, String chargerType, boolean isLocal) {
		super(stationName, sid, cid, chargerType);
		this.isLocal = isLocal;
	}

	public boolean isLocal() {
		return isLocal;
	}

	public void setLocal(boolean isLocal) {
		this.isLocal = isLocal;
	}

	@Override
	public String finalInfo() {
		String isLocalCharge = super.finalInfo();
		if(isLocal) {return isLocalCharge + " 오프라인 충전기 유무: " + "오프라인";
		}
		else {return isLocalCharge + " 오프라인 충전기 유무: " + "온라인";}
		// return isLocalCharge + "오프라인 충전기 유무: " + isLocal;
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
