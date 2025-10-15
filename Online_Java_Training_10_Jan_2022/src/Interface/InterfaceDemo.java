package Interface;

interface Shape {

	int length = 10; // By Default final & static Variable
	int width = 20; // By Default final & static Variable

	// 1-Abstract Method
	
	//private abstract void abc();
	//protected abstract void abcd();  //not allowed
	
	public abstract void circle(); // abstract Method

	public void circle1(); // By Default abstract method // Interface allowed Only Abstract Method in java
					// 8 Previously version that time 

	// Java 8 Version After-- Only Static and Default Method Allowed
	default void square() {
		System.out.println("this is square.........default Method");
	}

	static void rectangle() {
		System.out.println("This is rectangle.....Static Method");
	}

	// This method Not allowd in Interface

//		void square()
//		{
//			System.out.println(); // not Body allowed
//		}

	// public method not allwed in interface
//	   public void square()
//	   {
//		System.out.println();
//	   }

}

public class InterfaceDemo implements Shape {	

	@Override
	public void circle() {
		System.out.println("this is circle-------- abstract method..");
	}

	@Override
	public void circle1() {
		System.out.println("this is circle-------- non-abstract method..");
		
	}
	
	public static void main(String[] args) {
		
		InterfaceDemo id=new InterfaceDemo();
		
		id.circle();  //abstract
		id.circle1(); // non-abstract
		
		id.square();  // default
		Shape.rectangle(); // static

	}
}
