package exercice3;

public class TestPolimorphisme {

	public static void main(String[] args) {
		Vahicule car = new Car (100 , " Essence ") ; 
		Vahicule bike = new Bicycle (20) ;
		Vahicule[] vehicules=new Vahicule[2];
		vehicules[0]=car;
		vehicules[1]=bike;
		for(Vahicule v:vehicules) {
			v.move();
		}

		
		
		
	}

}
