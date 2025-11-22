package exercice2;

public class TestAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal dog=new Dog("Bobby");
		Animal cat=new Cat("Tama");
		dog.makeSound();
		dog.introduce();
		
		cat.makeSound();
		cat.introduce();

		

	}

}
