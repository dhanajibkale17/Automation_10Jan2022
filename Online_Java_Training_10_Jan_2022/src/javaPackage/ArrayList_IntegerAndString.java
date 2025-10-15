package javaPackage;

import java.util.ArrayList;

public class ArrayList_IntegerAndString {

	public static void main(String[] args) {
		
		ArrayList<Integer>Num = new ArrayList<Integer>();
		Num.add(10);
		Num.add(20);
		Num.add(30);
		Num.add(40);
		
		ArrayList<String>Str = new ArrayList<String>();
		Str.add("ABC");
		Str.add("XYZ");
		Str.add("NULL");
		
		for(int i:Num) {
			
			System.out.print( i+",");
		}
		
		System.out.println("");
		
		for(String s:Str) {
			System.out.print( s +",");
		}
	}

}
