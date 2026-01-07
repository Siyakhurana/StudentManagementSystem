import java.util.*;
public class arithmetic {
    public static void main(String[] args) {
        
        // int a = 12;
        // int b = 8;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :" );
        int num1 = sc.nextInt();

        System.out.println("Enter second number");
        int num2 = sc.nextInt();
        int add = num1 + num2;
        int div=num1/num2;

        System.out.println(add);
        System.out.println(div);
    }
}
