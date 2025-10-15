package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;



public class HashMapTest {

	public static void main(String[] args) {
		
		//Decelaration
		HashMap hm =new HashMap();
		//Map hm=new HashMap();		
		//HashMap<Integer,String> hm =new HashMap<Integer,String>();
		
		//Adding Pair
		
		hm.put(101,"john");
		hm.put(102,"Scott");
		hm.put(103,"Mary");
		hm.put(104,"Scott");
		hm.put(102,"David");
		
		//print the paired Data
		System.out.println(hm);
		
		System.out.println("size Of HashMap : "+hm.size()); //4
		
		//remove pair
		hm.remove(103);//
		System.out.println("After removing pair : "+hm);//After removing pair : {101=john, 102=David, 104=Scott}
		
		//access value of key
		System.out.println(hm.get(101));//David
		
		//get all the keys from hashmap
		System.out.println(hm.keySet()); //[101, 102, 104]
		//get all the Values from hashmap
		System.out.println(hm.values()); //[john, David, Scott]
		//get all the keys & Values from hashmap
		System.out.println(hm.entrySet()); //[101=john, 102=David, 104=Scott]
		
		//using for..each
		/*
		for(int k:hm.keySet())
		{
			System.out.println(k+"    "+hm.get(k));
		}*/
		
		Iterator<Entry<Integer,String>>it =hm.entrySet().iterator();
		
		while(it.hasNext())
		{
			Entry<Integer,String>entry=it.next();
			System.out.println(entry.getKey()+"   "+entry.getValue());
		}
		
		//clear HashMap
		hm.clear();
		System.out.println(hm.isEmpty());
		
	}
}
