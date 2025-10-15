package com.facebook.genericPage;

public class Student3 

{	
	    int id;  
	    String name;  
	  
	    void display(){
	        System.out.println(id+" "+name);
	        
	        
	    }  
	  
	    public static void main(String args[]){  
	        Student3 s1=new Student3();  
	        Student3 s2=new Student3();  
	        s1.display();  
	        s2.display();
	        
	        System.out.println("Print"+10+20);
	        System.out.println(10+20+"Print");
	    }  
	
}
