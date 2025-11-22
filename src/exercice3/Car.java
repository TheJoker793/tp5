package exercice3;

public class Car extends Vahicule{
	private String fuelType ; // ex : " Essence " , " Diesel " , " Electrique "

	public Car(int speed,String fuelType) {
		super(speed);
		this.fuelType=fuelType;
	
	}
	
	@Override
	public void move() {
		System.out.println("Le vehicule se deplace a "+ this.speed+" km/h avec un carburant "+fuelType);
	}


	

}
