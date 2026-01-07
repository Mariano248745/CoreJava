

public class Assignment {
    public static void main(String[] args) {
        int n = 6; // put an rows 

        
            int i = 1; // i is *
            while (i <= n) {
                int num = 1;
                while (num <= i) {
                    System.out.print("*");
                    num++;
                }
                System.out.println();
                i++;
               
            }
            System.out.println("END OF LOOP"); 
        
    }
}
