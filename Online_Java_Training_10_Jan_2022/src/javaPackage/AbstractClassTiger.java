package javaPackage;

public class AbstractClassTiger extends AbstractClassanimal {

	void eat() 
	{
		System.out.println("Tiger is Eating");
	}
	
	public static void main(String[] args) {

		// We can not create an object of abstract class and interface
		AbstractClassTiger ac2 = new AbstractClassTiger();
		ac2.eat();
		
		// We can not create an object of abstract class and interface
				AbstractClassDog ac3 = new AbstractClassDog();
				ac3.eat();
		
	}

	

}
