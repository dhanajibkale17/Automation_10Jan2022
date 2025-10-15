package Day2_AssessModifier_Variable_Method;

import Day1_AssessModifier_Variable_Method.Test1;

public class Test3 {
	
	public static void main(String[] args) {

	//public
		System.out.println("===========public outside package Call using import class===========");
		Test1 t1 = new Test1();

		System.out.println(t1.x4);

		t1.m4();	

	}
	
}

