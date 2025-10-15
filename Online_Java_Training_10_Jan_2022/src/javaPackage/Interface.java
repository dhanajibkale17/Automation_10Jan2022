package javaPackage;

import java.awt.Rectangle;

interface shape
{
   //1- Interface Variable Declared	
	int length=10;  // By Default Variable Decelared as Static & Final
	int width=20;
	
	//2-Method Declared
	
	//a-Abstract Method
	 void circle(); //No Method Implementation in Interface but Call this method that time this is implementation public mention
	 
	 default void square()
	 {
		System.out.println("this is square --- default Method"); 
	 }
	 static void rectangle()
	 {
		System.out.println("this is rectangle	 --- static Method"); 
	 }
}

public class Interface implements shape {

	public void circle()
	{
		System.out.println("this is circle ---- abstract method");
	}
	
	void triangle()
	 {
		System.out.println("this is triangle	 ---  Method"); 
	 }
	
	int x=100,y=200;
	
	public static void main(String[] args) {
		
		// scenario-1  - Class
		Interface inface=new Interface();
		inface.circle();  // abstract class
		inface.square();  //default method
		shape.rectangle(); //shape in an intercase //Static method directly access from interface
		
		System.out.println(inface.x+inface.y);
		
		
		// scenario-2 Interface
		shape sh=new Interface();
		sh.circle(); //abstract method
		sh.square(); //default method
		shape.rectangle(); //static method can diectly access from interface.
		
		System.out.println(shape.length * shape.width); //accessing static variables directly.
		
		//System.out.println(sh.x+sh.y);  //we cant not access
	}
	 	
}
