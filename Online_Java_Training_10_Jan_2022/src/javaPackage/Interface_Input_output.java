package javaPackage;

import java.util.Scanner;

public class Interface_Input_output implements Interface_client{
	
	String name;
	double sal;

	//@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		System.out.println("Enetr Username :- ");
		name=in.nextLine();
		
		System.out.println("Enter Salary :- ");
		sal=in.nextDouble();		
	}

	//@Override
	public void output() {
		System.out.println(name+" "+sal);		
	}

	public static void main(String[] args) {
	
		Interface_client c = new Interface_Input_output();
		c.input();
		c.output();

	}

}
 