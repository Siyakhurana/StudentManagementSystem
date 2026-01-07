import java.util.*;
public class CalculateCgpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1,m2,m3;
        float cgpa;

        System.out.println("Enter marks of 3subjects:");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();

        cgpa = (m1 + m2 + m3)/30.0f;


        System.out.println("CGPA = " + cgpa);

    }
}
