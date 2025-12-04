package sample.copy;

import java.util.ArrayList;

public class CoreJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//  
//		// Variables concept 
		int num=3;
		String words="Java Core";
		char letter='S';
		double dec = 4.22;
		boolean condition=true;
		
		System.out.println(num + "\n" + words + "\n" + letter + "\n" + dec + "\n" + condition );
		
//		// Arrays concepts
//		int[] arr=new int[5];
//		arr[0]=1;
//		arr[1]=3;
//		arr[2]=6;
//		arr[3]=8;
//		arr[4]=9;
//		
//		int[] arr1= {2,4,3,5,6,3,12,34,23,56,78,42,23};
//		
//		String[] name= {"Java","Selenium","RestAssured"};
//		 
//		System.out.println(arr[0] + "\n" + arr[1] + "\n" +arr[2]+ "\n" + arr[3]+ "\n" + arr[4]);
//		System.out.println("\n" + arr1[3]);
//	
//      	// For loop concepts
//		for(int i=0; i<=4; i++)
//		{
//			System.out.println(arr[i]);
//		}
//		for(int j=0 ; j<=4 ; j++)
//		{
//			System.out.println(arr1[j]);
//		}
//		for(int k=0 ; k<name.length ; k++)
//		{
//			System.out.println(name[k]);
//		}	
//	
//		// Enhancing the for loop 
//		for( String s : name)
//		{
//			System.out.println(s);
//		}
//		for( int r : arr1)
//		{
//			System.out.println(r);
//		}
//		
//		// if else condition to print the selected integers
//		// print (2,4,6,12,34,56,78,42)
//		for(int n = 0 ; n<arr1.length ; n++)
//		{
//			if(arr1[n] %2 == 0)
//			{
//				System.out.println(arr1[n]);
//			}
//			else
//			{
//				System.out.println(arr1[n] + " is not multiple of 2");
//			}
//		}
//		
		// Array list concept 
		ArrayList<String> a= new ArrayList<String>();
		a.add("Java");
		a.add("Core");
		a.add("Selenium");
	    a.removeAll(a);
	    a.remove(2);
    	System.out.println(a.get(2));
		System.out.println(a);
        for(int m=0 ; m<a.size(); m++)
        {
        	System.out.println(a.get(m));
        }
        
    	System.out.println("********************");

        for(String value:a)
        {
        	System.out.println(value);
        }
		
        // checking the string is present using contain method 
        System.out.println("\n" + a.contains("Selenium"));
	}

}
