package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListTest {

	public static void main(String[] args) {
		
		//Declaration
		
		ArrayList mylist=new ArrayList();
		//List maylst=new ArrayList();		
		//ArrayList <Integer> mylist=new ArrayList <Integer>();
		//ArrayList <String> mylist=new ArrayList <String>();
		
		//Adding Data Into List
		
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add("A");
		mylist.add(100);
		mylist.add(true);
		mylist.add(null);
		mylist.add(null);		
	  
		//print list List
		System.out.println("Printing Data from ArrayList : " +mylist); //ArrayList : [100, 10.5, Welcome, A, 100, true, null, null]
		
		//size of List
		System.out.println("Size Of ArrayList :" +mylist.size());  //Size Of ArrayList :8
		
		//Remove element from ArrayList
		mylist.remove(5); //5 number object remove //true is object remove
		System.out.println("After Remove Array List : "+mylist);
		
		//Insert the data in this List
		mylist.add(2,"java");
		System.out.println("After Insert Array List : "+mylist);
		
		//Modifiy element in the List(Modify,change,Replase)
		mylist.set(2,"python");
		System.out.println("After Modify Array List : "+mylist);
		
		//Assess element in the list
		System.out.println("Assess Element : "+mylist.get(3));
		
		//How to Reading all the element/object from arraylist
		
		// using normal for loop
		
		System.out.println("Reading Data: "); 
		for(int i=0; i<mylist.size(); i++)
		{
						
			System.out.print(" , "+mylist.get(i)); 
		}
		
		//using for each.... loop
		System.out.println("");
		System.out.println("Reading Data: ");		
		 for(Object x:mylist)
		 {			 
			 System.out.print(" , "+x);
		 }
		 
		 //using iterator
		 
		 System.out.println("");
		 System.out.println("Reading Data: ");	
		 
		 Iterator it=mylist.iterator();
		 while(it.hasNext())
		 {
			 System.out.print(" , "+ it.next());
		 }
		 
		 System.out.println("");
		 
		 //checking List is Empty or not
		 System.out.println("Is ArrayList is Empty: "+mylist.isEmpty()); //Is ArrayList is Empty: false
		 
		 //Remove all the element from arraylist
		 
		 ArrayList mylist1 =new ArrayList();
		 mylist1.add(100);
		 mylist1.add("Welcome");
		 
		 mylist.removeAll(mylist1);
		 System.out.println("After Removing Multipal Element :-" +mylist); //After Removing Multipal Element :-[10.5, python, A, null, null]
		 
		 //remove all element in list
		 mylist.clear();
		 System.out.println("Is ArrayList is Empty: "+mylist.isEmpty());//true
		 
		 
	}
}
