package exercice2;

public class Dog extends Animal {

	public Dog(String name) {
		super(name);
	}

	@Override
	public void makeSound() {
		System.out.print("haw haw haw ");
		
	}

}
