package javaPackage;

public class ArrayDuplicate_First_ThenNonDuplicate {
	int [] arr={1, 2, 3, 4, 2, 7, 8, 8, 3,5,5,7}; 
		
	public void duplicate() 
	{ 
		 System.out.print("First Duplicate elements Then Non-Duplicate Element:- ");  
	        //Searches for duplicate element  
	        for(int i = 0; i < arr.length; i++){  
	            for(int j = i + 1; j < arr.length; j++){  
	            	if(arr[i] == arr[j]) {
	                    System.out.print(arr[i]+","); 
	                }	            	
	            }	            
	      } 	       
	}
	public void nonduplicate() 
	{
		 for (int m=0; m<arr.length; m++) {
			 int x= arr[m];			 
			 int count=0;
			 for (int n=0; n<arr.length; n++) {
				 if(arr[n]==x) {
					count++;					
				 }
			 }			 
			 if(count==1) 
			 {
				 System.out.print(arr[m]+",");
			 }
		 }		
	}	
	public static void main(String[] args) 
	{
		ArrayDuplicate_First_ThenNonDuplicate ad=new ArrayDuplicate_First_ThenNonDuplicate();	
		ad.duplicate();
		ad.nonduplicate();
	}
}