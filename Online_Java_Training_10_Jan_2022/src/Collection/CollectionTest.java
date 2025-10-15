package Collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionTest {

	public static void main(String[] args) {

		/*HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Jan");
		hm.put(2, "Feb");
		hm.put(3, "Mar");

		System.out.println(hm.get(1)); // Jan
		System.out.println(hm.get(2)); // Feb
		System.out.println(hm.get(3)); // Mar
		System.out.println(hm);*/
		
		/*
		Map<String,Integer>map=new HashMap <String,Integer>();
		
		map.put("A",10);
		map.put("B",30);
		map.put("C",20);		
		System.out.println(map);*/
		
		
		Set<String>h=new HashSet<String>();
		h.add("One");
		h.add("Two");
		h.add("Three");
		h.add("Four");
		h.add("One");
		h.add("Three");
		h.add("Four");
		h.add("One");
		h.add("Four");
		
		List<String>l=new ArrayList<String>();
		l.add("One");
		l.add("Two");
		l.add("Three");
		h.retainAll(l);
		System.out.println("Size:"+l.size()+h.size());
		
		

	}

}
