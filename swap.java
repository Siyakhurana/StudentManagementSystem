import java.util.*;
public class swap {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        System.out.println(" a no. before swaping");

        System.out.println("Enter a first number");
        int num1 = sc.nextInt();

        System.out.println("Enter a second number");
        int num2 = sc.nextInt();
         int temp;
         temp = num1;
        num1 = num2;
        num2 = temp;

      System.out.println("Number after swaping");
    }
}
