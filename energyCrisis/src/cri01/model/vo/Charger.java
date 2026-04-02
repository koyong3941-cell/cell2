package cri01.model.vo;

public class Charger<E> {
	
	private String stationName;
	private Integer sid;
	private Integer cid;
	private String chargerType;
	
	
	public Charger(String stationName, Integer sid, Integer cid, String chargerType) {
		super();
		this.stationName = stationName;
		this.sid = sid;
		this.cid = cid;
		this.chargerType = chargerType;
	}
	public Integer getSid() {
		return sid;
	}
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public Integer getCid() {
		return cid;
	}
	public void setCid(Integer cid) {
		this.cid = cid;
	}
	public String getStationName() {
		return stationName;
	}
	public void setStationName(String stationName) {
		this.stationName = stationName;
	}
	
	
	public String getChargerType() {
		return chargerType;
	}
	public void setChargerType(String chargerType) {
		this.chargerType = chargerType;
	}

	public String finalInfo() {
		return "충전소 이름: " + stationName + " 충전소 번호: " + sid + " 충전기 번호: "+cid + " 충전기 타입: "+ chargerType;
	}
	

}
