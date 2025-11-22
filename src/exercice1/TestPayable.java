package exercice1;

public class TestPayable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Payable e1=new Employe(1500);
		Payable e1=new Employe(1500);
		Payable f1=new Freelencer(120.0,20);
		System.out.println(" Salaire de l’employe: "+e1.calculPay());
		System.out.println("Paiement du freelance: "+f1.calculPay());


	}

}
