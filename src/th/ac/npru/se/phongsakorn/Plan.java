package th.ac.npru.se.phongsakorn;

public abstract class Plan {
	protected double rate;
	public abstract void getRate();
	
	public void calculateBill(int units) {
		System.out.println(units * this.rate);
	}
}