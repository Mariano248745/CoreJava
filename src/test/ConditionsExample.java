package test;

public class ConditionsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1 = 30;
		int num2 = 30;
		
		if(num1 == num2) {
			System.out.println("Matching");
		}else if(num1 > num2) {
			System.out.println("Num1 is bigger");
		}else {
			System.out.println("Num2 is bigger");
		}
		
		String name1 = "Bryan";
		String name2 = "bryan";
		
		//if(name1.equals(name2)) {
		if(name1.equalsIgnoreCase(name2)) {
			System.out.println("Names Matching");
		}else {
			System.out.println("Names Not Matching");
		}

	}
}