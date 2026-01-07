package oops;

public class Calculator {
	
	public Calculator() {
		
		System.out.println("Welcome to my calculator");
	}
	
	public void add(int num1, int num2) {
		System.out.println(num1 + num2);
	}
	
	public void sub(int num1, int num2) {
		System.out.println(num1 - num2);
	}
	
	public boolean isEven(int num) {
		
		//16;
		boolean flag = false;
		
		// when num is even the rem will be zero
		
		int rem = num % 2;
		if(rem == 0) {
			flag = true;
		}
		
		return flag;
	}
	
	public boolean isOdd(int num) {
		
		boolean flag = false;
		
		// when num is even the rem will be zero
		
		int rem = num % 2;
		if(rem != 0) {
			flag = true;
		}
		
		return flag;
		
		
		
		
		
	}
}
