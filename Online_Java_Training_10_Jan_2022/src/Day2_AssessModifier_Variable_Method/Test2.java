package Day2_AssessModifier_Variable_Method;

import Day1_AssessModifier_Variable_Method.Test1;

public class Test2 extends Test1 {

	public static void main(String[] args) {

		//default
		System.out.println("===========default===========");
		Test1 t1=new Test1();
		
		System.out.println(t1.x4);
		
		t1.m4();	

		//protected
		System.out.println("===========protected===========");
		Test2 t2 = new Test2();

		System.out.println(t2.x3);

		t2.m3();

	}

}
