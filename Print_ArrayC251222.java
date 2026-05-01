
package print_array.c251222;

import java.util.Scanner;
public class Print_ArrayC251222 {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for (int i = 0; i < 5; i++)
            arr[i] = sc.nextInt();

        for (int num : arr)
            System.out.print(num + " ");
    }
    
}
