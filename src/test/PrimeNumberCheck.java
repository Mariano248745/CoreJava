package test;

public class PrimeNumberCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// print all the prime number between 1 to 50

		int num = 2;

		while (num < 100) {

			boolean flag = true;

			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					flag = false;

				}
			}
			if (flag) {
				System.out.println("Number is " + num);
				System.out.println("Number is Prime? " + flag);

			}
			num++;

		}
	}
}
