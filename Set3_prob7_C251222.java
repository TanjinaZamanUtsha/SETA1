
package set3_prob7_c251222;
 
import java.util.Scanner; 
public class Set3_prob7_C251222 {

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in); 
        int x; 
        System.out.print("Enter assignment starting time, x : "); 
        x = sc.nextInt(); 
        if (x + 3 <= 10) { 
            System.out.println("Can complete all assignments"); 
        } else { 
            System.out.println("Can not complete all assignments");
        }
    }
 }
