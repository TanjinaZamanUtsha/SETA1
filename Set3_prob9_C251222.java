
package set3_prob9_c251222;

import java.util.Scanner;
public class Set3_prob9_C251222 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int x, y; 
        System.out.print("Enter working hour per day, X: "); 
        x = sc.nextInt(); 
        System.out.print("Enter working hour on Wednesday, Y: "); 
        y = sc.nextInt(); 
        int total = (x * 4) + y; 
        System.out.println("total number of working hours in one week = " + total);
    }
 }
