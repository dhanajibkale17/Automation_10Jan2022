package javaPackage;

public class Interface_Multpal_Inheritances_Class1 extends Interface_Multpal_Inheritances_Class2  implements Interface_Multipal_Inheritances1,Interface_Multipal_Inheritances2 {

	
	public void m1() {
		
		System.out.println("Abstract Method x Value :" + x);
		
	}

	
	public void m2() {
		
		System.out.println("Abstract Method y Value :" + y);
	}
	
	public static void main(String[] args) {
		Interface_Multpal_Inheritances_Class1 c1=new Interface_Multpal_Inheritances_Class1();
		
		c1.m1();
		c1.m2();
		
		c1.m3();
		

	}

	

}
