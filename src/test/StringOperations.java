package test;

public class StringOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String fName = "James";
		String lName = "Bond";
		String space = " ";
		String fullName = fName + space + lName;
	
		System.out.println(fName);
		System.out.println(lName);
		System.out.println(fullName);
		
		System.out.println("Length of fullName is " + fullName.length());
		System.out.println("First char is " + fullName.charAt(0));
		System.out.println("Last char is " + fullName.charAt(fullName.length() - 1));
		
		String newName = fullName.replace("Bond", "Williams");
		System.out.println("New Name is " + newName);
		System.out.println("Upper case is " + newName.toUpperCase());
		System.out.println("Lower case is " + newName.toLowerCase());
		
		}
		
	}


