package oops;

public class RunnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// p1 will use default Constructor
		Person p1 = new Person();
		
		//p2 will use parameterized Constructor
		Person p2 = new Person("Florence", 21,111111, "Singapore");
		
		p1.name = "Ginnie";
		p1.age = 22;
		p1.ssn = 12345;
		p1.city = "Manila";
		
		p1.Display();
		p2.Display();
		
		Calculator cal = new Calculator();
		cal.add(23, 23);
		cal.sub(45, 15);
		
		System.out.println(cal.isEven(51));
		System.out.println(cal.isOdd(13));
		
		Employee e1 = new Employee();
		
		e1.salary = 1000;
		e1.empId =111;
		e1.companyName = "google";
		e1.name = "Ronnie";

		e1.DisplayEmployee();
	}
	
}
