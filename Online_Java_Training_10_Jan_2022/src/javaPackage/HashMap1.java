package javaPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HashMap1 {

	public static void main(String[] args) {

		/*HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Jan");
		hm.put(2, "Feb");
		hm.put(3, "Mar");

		System.out.println(hm.get(1)); // Jan
		System.out.println(hm.get(2)); // Feb
		System.out.println(hm.get(3)); // Mar
		System.out.println(hm);*/
		
		
		Map<String,Integer>map=new HashMap <String,Integer>();
		
		map.put("A",10);
		map.put("B",30);
		map.put("C",20);
		
		System.out.println(map);

	}

}
