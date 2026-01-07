package oops;

public class Person {
	
	String name;
	int age;
	int ssn;
	String city;
	
	//Constructor is a special method
	//It will have same name as class
	//It will not return any value
	
	// Default Constructor
	public Person() {
		
		System.out.println("Default constructor");
	}
	
	// Parameterized Constructor
	public Person(String s1, int n1, int n2, String s2 ) { 
		
		name = s1;
		age = n1;
		ssn = n2;
		city = s2;
	}
	
	public void Display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(ssn);
		System.out.println(city);
	}

}
