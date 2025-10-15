package WrapperClasses;

import scala.ValueOf;

public class DataConversionMethod {

	public static void main(String[] args) {

       //String s="Welcome";              // can not convert to int   
       //int number=Integer.parseInt(s); //  NumberFormatException
       
		System.out.println("============String----->int,double,bool=================");
		//String(Interger format) ---> Int
	   String s1="10";
       String s2="20";
       System.out.println("Interger: "+Integer.parseInt(s1)+Integer.parseInt(s2));
       
       //String ---> Double
       String s3="10.5";
       String s4="20.5";
       System.out.println("Double :"+ Double.parseDouble(s3)+Double.parseDouble(s4));
       
       //String --->bool
       String s5="true";    //other than true, if you pass any string that will return false;
       System.out.println("Boolean: "+Boolean.parseBoolean(s5));

       
       
       System.out.println("============int,double,bool,char=====>String============");
       //int,double,bool,char=====>String
       int a=10;
       double b=10.5;
       char c='A';
       boolean d=true;
       
       String s=String.valueOf(a);
       System.out.println("Int :" + a);
       
       s=String.valueOf(b);
       System.out.println("double :" + b);
       
       s=String.valueOf(c);
       System.out.println("Char :" + c);
       
       s=String.valueOf(d);
       System.out.println("boolean :" + d);      
       
       
	}

}
