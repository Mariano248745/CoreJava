package test;

public class LoopsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//print the number from 1 to 20
		
		int num = 1;
		
		while (num <=20) {
		
		System.out.println(num);
		num = num + 1;
	}
		// print the value from 20 to 1
		System.out.println("End of first while loop");
		int num1 = 20;
		while (num1 >= 1) {
			System.out.println(num1);
	    num1--;
	    
	    System.out.println("End of second loop");
	    
	    // Print the table of 13
	    
	    int num2 = 13;
	    int i = 1;
	    
	    while (i <=10) {
	    	System.out.println(num2 * i);
	    	i++;
	    }
	    
	    // Find the sum of all digits in the given number
	    
	    int num3 = 1712;
	    int out = 0;

	    while (num3 > 0) {
	    	int rem = num3 % 10; // 1
	    	num3 = num3 / 10; // 
	    	out = out + rem; // 3 + 7 = 10
	    
	        
	    }
		
}
	}
}