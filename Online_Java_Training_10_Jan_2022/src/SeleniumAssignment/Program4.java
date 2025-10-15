package SeleniumAssignment;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import cucumber.api.cli.Main;

public class Program4 {
	
	public static void main(String[] args) {
		personList();
		System.out.println("");
		oddNumberKill();
		
	}

	//@BeforeTest()
	public static void personList() {
		System.out.println("Person List:");
		for (int i = 1; i <= 100; i++) {
			System.out.print(i + ",");

		}
	}

	//@Test()
	public static void oddNumberKill() {
		System.out.println("Odd Number Kill List:");

		for (int i = 1; i <= 100; i++) {
			if (i % 2 != 0) 
			{

				System.out.print(i + ",");

			}
			
			else if(i % 2 == 0)
			{
			System.out.print(i+",");
			}
		}
		
		

	}
}