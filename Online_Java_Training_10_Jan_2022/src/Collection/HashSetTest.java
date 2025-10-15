package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetTest {

	public static void main(String[] args) {
		
		//Deceleration
		
		HashSet myset=new HashSet();
		//Set myset=new HashSet();		
		//HashSet<String>myset=new HashSet<String>();
		
		//Adding Data in HashSet
		
		myset.add(100);
		myset.add(11.5);
		myset.add("Welcome");
		myset.add(true);
		myset.add("A");
		myset.add(100);
		myset.add(null);
		myset.add(null);
		
        System.out.println("Insration Order : "+myset); 
        //Insration Order : [null, A, 100, 11.5, Welcome, true]  
        //Remove Duplicate Auto Delete 
        //Same Order not Print//Not Duplicate/Not duplcate Null
        //Insration Order : [null, A, 100, 11.5, Welcome, true]
        
        //size of hashset
        //myset.size();
        System.out.println("Size of HashSet : "+ myset.size());
        
        //Removing element
        myset.remove(11.5);
        System.out.println("After Remove Emelent:"+myset);//After Remove Emelent:[null, A, 100, Welcome, true]
        
        //Inseration element-  Not Possible
        //Access Element HaseSet -- Not Possible
        
        //Converting HashSet to ArrayList
        ArrayList al=new ArrayList(myset);
        System.out.println("ArrayList :" +al);//ArrayList :[null, A, 100, Welcome, true]
        System.out.println(al.get(2)); //100
        
        
        //onces convert HashSet to Arrlist perform to action in arraylist.
        
        //Read all the Element using for..each
        
        for(Object x:myset)
        {
        	System.out.print(","+x); //,null,A,100,Welcome,true
        }
        
        //using Iterator
        
        Iterator <Object> it=myset.iterator();
        while(it.hasNext())
        {
        	System.out.println(it.next());
        } 
        
        //clearing all the elements in hashset
        myset.clear();
        System.out.println(myset.isEmpty());//true
     }
}
