package test;

public class Assignment {
	
	    public static void main(String[] args) {

	        int row = 1;

	        while (row <= 7) {
	            int col = 1;

	            while (col <= row) {
	                System.out.print("*");
	                col++;
	            }

	            System.out.println(); 
	            row++;
	            
	        }
	    }
	}


