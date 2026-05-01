package sort.c251222;

import java.util.Scanner;
import java.util.Arrays;
public class SortC251222 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        Arrays.sort(arr);

        System.out.println("Sorted Array:");
        for (int num : arr)
            System.out.print(num + " ");
    }
 }
