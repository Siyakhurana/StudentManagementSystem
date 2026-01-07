
import java.util.Scanner;

class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c, d, e;
        float percentage;

        System.out.println("Enter marks of 5 subjects:");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        percentage = (a + b + c + d + e) / 5.0f;

        System.out.println("Percentage = " + percentage + "%");
    }
}
