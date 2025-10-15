package javaPackage;

import java.util.HashMap;
import java.util.Map;

public class String_DuplicateCharCount {
	//Infosys
	
	public static void main(String[] args) {
		String str = "Volley ball Dhanaji KAle";
        str=str.toLowerCase().replaceAll("\\s","");
        
        Map<Character,Integer>charCount=new HashMap<>();
        for(char ch:str.toCharArray())
        {
         charCount.put(ch,charCount.getOrDefault(ch,0)+1);   
        }
        for(Map.Entry<Character, Integer> entry:charCount.entrySet())
        {
            if(entry.getValue() > 1)
            {
                System.out.println(" Character: " + entry.getKey() + " : " + entry.getValue() + " Times ");
            }
        }
	}

}
//Output :
// Character: a : 4 Times 
//Character: e : 2 Times 
//Character: l : 5 Times 

