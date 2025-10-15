package Day1_AssessModifier_Variable_Method;

public class Test1 {

	// Private Variable,Method---(only with in the Class Access)

	private int x1=100;
	
	private void m1()
	{
		System.out.println("this is m1....");
	}

	// Norma // Default Variable,Method---Only with in the Package
	int x2=100;
	
	void m2()
	{
		System.out.println("this is m2....");
	}
	
	
	//protected variable,method---Ouside of the package using Super Class(Inheritances)

	protected int x3 = 100;

	protected void m3() {
		System.out.println("this is m3....");
	}
	
	
	// Every ware -- import is used to package level main important.
	public int x4 = 100;

	public void m4() {
		System.out.println("this is m4....");
	}	

}
