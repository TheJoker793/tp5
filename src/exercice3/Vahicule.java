package exercice3;

public class Vahicule {
	protected int speed ; // en km/h
	public Vahicule (int speed ) {
		this.speed=speed;
	}
	public void move() {
		System.out.println("Le vehicule se deplace a "+ this.speed+" km/h");
	}

}
