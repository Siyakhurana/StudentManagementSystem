import java.util.*;
public class TakingInput {
    public static void main(String[] args) {
        System.out.println("Taking input from the user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1");
        float a = sc.nextFloat();
        System.out.println("Enter number2");
        float b = sc.nextFloat();

        float sum = a+b;
        System.out.println("the sum of number is:"+ sum);
        

    }
}
