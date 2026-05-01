
package set03_prob05.c251222;
import java.util.Scanner;
public class Set03_prob05C251222 {

   public static void main(String[] args) {
          Scanner sc = new Scanner(System.in); 
        int a, b, c; 
        System.out.print("Enter numbers A,B,C : "); 
        a = sc.nextInt(); 
        b = sc.nextInt(); 
        c = sc.nextInt(); 
        if ((double) (a + b) / 2 > c) { 
            System.out.println("The average of A and B is strictly greater than C"); 
        } else { 
            System.out.println("The average of A and B is strictly not greater than C");
        }
    }
 }
