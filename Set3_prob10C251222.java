
package set3_prob10.c251222;
import java.util.Scanner; 
public class Set3_prob10C251222 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in); 
        int B1, B2, B3; 
        System.out.print("Enter B1: "); 
        B1 = sc.nextInt(); 
        System.out.print("Enter B2: "); 
        B2 = sc.nextInt(); 
        System.out.print("Enter B3: "); 
        B3 = sc.nextInt(); 
        if ((B1 == 0 && B2 == 0) || (B2 == 0 && B3 == 0) || (B3 == 0 && B1 == 0)) { 
            System.out.println("Water filling time"); 
        } else { 
            System.out.println("Not now");
        }
    }
 }
