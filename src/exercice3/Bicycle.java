package exercice3;

public class Bicycle extends Vahicule {

	public Bicycle(int speed) {
		super(speed);
	}
	
	@Override
	public void move() {
		System.out.println("Le vehicule se deplace a "+ this.speed+" km/h");
	}


}
