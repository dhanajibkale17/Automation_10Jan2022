package com.facebook.genericPage;

public class a {

	public static void main(String[] args) 
	{
		String input = new String("Dhanaji");
        String output = new String();

        for (int i = 0; i < input.length(); i++) {
            for (int j = 0; j < output.length(); j++) {
                if (input.charAt(i) != output.charAt(j)) {
                    output = output + input.charAt(i);
                    System.out.println(" "+output);
                    
                }
                
            }
            //System.out.println("String Remove :-"+output);
            //System.out.println("String Remove :-"+output[i]);
        }
        //System.out.println("String Remove :-"+output);
	}

}
