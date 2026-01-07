
import java.util.Scanner;

public class area_of_triangle{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a base");
        double base = sc.nextDouble();

        System.out.println("Enter a height");
        double height = sc.nextDouble();

    double area_of_triangle = 0.5*base*height;
    System.out.println("Area of triangle is" + area_of_triangle);

    }
}
