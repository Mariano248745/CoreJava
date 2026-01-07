package test;

public class ArrayExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = { 3, 5, 7, 12, 17 };
		
		String[] names = {"Nik", "Ginnie", "Iris", "Bryan", "Florence" };
		
		char[] vowels = { 'a', 'e', 'i', 'o', 'u' };
		
		System.out.println("Total values in numbers array " + numbers.length);
		System.out.println("First value " + numbers[0]);
		System.out.println("Last value " + numbers[numbers.length - 1]);
		
		// Exercise
		
		String str1 = "clean world green world";
		String[] output = str1.split(" "); // {"clean", "world", "green", "world"}
		System.out.println(output[2]);
		
		String str2 = "Today is Wednesday and I am feeling lucky";
		
		String out1 = str2.split("and")[0]; // "Today is Wednesday"
		String out2 = str2.split("and")[1]; // "I am feeling lucky"
		
		System.out.println(out1);
		System.out.println(out2);
	}

}
