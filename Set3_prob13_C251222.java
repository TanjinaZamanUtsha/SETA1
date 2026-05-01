
package set3_prob13_c251222;

import java.util.Scanner; 
public class Set3_prob13_C251222 {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        char x; 
        System.out.print("Enter topic name, X: "); 
        x = sc.next().charAt(0); 
        if (x == 'A' || x == 'B' || x == 'C') { 
            System.out.println("Yes"); 
        } else { 
            System.out.println("No");
        }
    }
 }
