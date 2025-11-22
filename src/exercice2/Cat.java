package exercice2;

public class Cat extends Animal{

	public Cat(String name) {
		super(name);
	}

	@Override
	public void makeSound() {
		System.out.print("miaw miaw miaw ");
		
	}

}
