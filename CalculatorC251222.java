
package calculator.c251222;
import java.util.Scanner; 
public class CalculatorC251222 {
   public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println("Enter operator (+, -, *, /):");
        char op = sc.next().charAt(0);

        int result = 0;

        if (op == '+') result = num1 + num2;
        else if (op == '-') result = num1 - num2;
        else if (op == '*') result = num1 * num2;
        else if (op == '/') result = num1 / num2;

        System.out.println("Result: " + result);
    }
}

        