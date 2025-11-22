package exercice1;

public class Freelencer implements Payable {

	private int hoursWorked;
	private double hourlyRate;
	public Freelencer(double hourlyRate,int hoursWorked) {
		this.hourlyRate=hourlyRate;
		this.hoursWorked=hoursWorked;
	}
	
	@Override
	public double calculPay() {
		// TODO Auto-generated method stub
		return this.hourlyRate*this.hoursWorked;
	}

}
