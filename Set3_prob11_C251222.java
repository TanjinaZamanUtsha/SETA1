
package set3_prob11_c251222;

import java.util.Scanner; 
public class Set3_prob11_C251222 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in); 
        double N; 
        System.out.print("Enter kg of pulp, N: "); 
        N = sc.nextDouble(); 
        double total = N * 10; 
        System.out.println("Number of notebook = "+(int)Math.floor(total));  
    }
 }
