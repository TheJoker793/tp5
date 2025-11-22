package exercice1;

public class Employe implements Payable{
	private double monthlySalary;
	public Employe(double monthlySalary) {
		this.monthlySalary=monthlySalary;
	}

	@Override
	public double calculPay() {
		// TODO Auto-generated method stub
		return this.monthlySalary;
	}

}
