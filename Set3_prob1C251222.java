
package set3_prob1.c251222;

import java.util.Scanner; 
public class Set3_prob1C251222 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in); 
        int A, C; 
        System.out.print("Enter A: "); 
        A = sc.nextInt(); 
        System.out.print("Enter C: "); 
        C = sc.nextInt(); 
        if ((A + C) % 2 == 0) { 
            System.out.println("There exists B"); 
        } else { 
            System.out.println("There does not exist B");
        }
    }
 }
