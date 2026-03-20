	package lunchbill;
	
import java.time.OffsetDateTime;
	
public class FindLunchMenu { // *public static > Change as private
		
		private String foodProduct = "default"; // foodProduction name for exhibit at print 
		private double foodPrice; // foodPrice for calCulate for Logic
		private int personCount = 5; // personal count for calCulate Logic
		private static final double VAT_RATIO = 0.1; // VAT tax coefficient for calculation
		private static final double DISCOUNT_THRESHOLD = 40000; //Discount Threshold, Change this threshold amount when policy changed after
		private static final double DISCOUNT_AMOUNT = 3000; // Discount Amount
		private OffsetDateTime orderTime = OffsetDateTime.now(); // Purchase Time
		private String inPutValue; // Typer for order
		private int foodOrderCount; // Customer's order count
		
		public int getFoodOrderCount() {
			return foodOrderCount;
		}
		public void setFoodOrderCount(int foodOrderCount) {
			this.foodOrderCount = foodOrderCount;
		}
		//Object BluePrint
		public String getInPutValue() {
			return inPutValue;
		}
		public void setInPutValue(String inPutValue) {
			this.inPutValue = inPutValue;
		}
		public String getFood() {
			return foodProduct;
		}
		public void setFood(String food) {
			this.foodProduct = food;
			}
		public double getFoodP() {
			return foodPrice;
		}
		public void setFoodP(double foodP) {
			this.foodPrice = foodP;
		}
		public int getPersonC() {
			return personCount;
		}
		public void setPersonC(int personC) {
			this.personCount = personC;
		}
		
		public double getFinalCalc() {
			double priceCalc = foodPrice*personCount;
			double middleCalc = priceCalc+(priceCalc*VAT_RATIO); // VAT 계수 계산
			double floorCalc = Math.floor(middleCalc/10)*10; // 10 원 절삭 
			if (floorCalc >= DISCOUNT_THRESHOLD) { // 3000원 할인 로직
			return floorCalc-DISCOUNT_AMOUNT;}
			return floorCalc;}
		
		public OffsetDateTime getorderTime() { //Ordertime has been changed as OffsetDateTime.now
			return orderTime;
		}
		

	}