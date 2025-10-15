package javaPackage;

import java.util.ArrayList;
import java.util.List;

public class Array_SynchroList {
	
	static List<String> synList=new ArrayList<>();

	public static void main(String[] args) {
		
		for (int i=0; i<10; i++)
		{
		synList.add("Iteam"+i);
		}
		System.out.println(synList +",");
		

	}

}
