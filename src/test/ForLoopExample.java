package test;

public class ForLoopExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// print the numbers from 1 to 10 using for loop
		
		for(int i = 1; i <= 20; i++) {
			
			System.out.println(i);
		}
		
		System.out.println("End of first for loop");
		
		// print from 20 to 1
		
		for(int i = 20; i >= 1; i--) {
			System.out.println(i);
		}
		
		System.out.println("End of second for loop");
		
		// print the table for number
		
		int num = 23;
		
		for (int i = 1; i <=10; i++) {
			System.out.println(num * i);
		}
		
		// for each loop
		
		int[] numbers = { 3, 5, 7, 12, 17 };
		
		for(int n:numbers) {
			System.out.println(n);
		}
		
		// Using for each loop print all the words present in the string
		
		String str = "Java is programming language";
		
		String[] words = str.split(" ");
		
		System.out.println("Total words are " + words.length);

		for (String w: words) {
		    System.out.println(w);
		    
		}
	}

}
