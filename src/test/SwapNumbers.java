package test;

public class SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1 = 20;
		int num2 = 15;
		
		System.out.println("Before swaping");
		System.out.println("Num1 is " + num1);
	    System.out.println("Num2 is " + num2);
		
	    //swap the numbers and print
		//num1 = 15;
		//num2 = 20;
		
		// Method - use temp variable to swap the numbers
	    
        int temp = 0;

        temp = num1; // 20
        num1 = num2;
        num2 = temp;

        System.out.println("After swaping");
        System.out.println("Num1 is " + num1);
        System.out.println("Num2 is " + num2);
        
        // Method2 - without using temp variable
        
        int a = 50;
        int b = 60;
        
        a = a + b; // 110
        b = a - b; // 50
        a = a - b; // 60
        
        System.out.println("After swaping");
        System.out.println("a is " + a);
        System.out.println("b is " + b);
        
        
        
        
        

	}

}
