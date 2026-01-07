// import java.util.*;
// public class Switch_case {
//     public static void main(String[] args) {
//         //int var;
//         System.out.println("Enter your age");
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();

//         switch(age) {
//         case 18:
//             System.out.println("You are become a adult");
//             break;
//         case 23:
//             System.out.println("You are going to join a job");
//             break;
//         case 60:
//             System.out.println("You are going to retried");
//             break;
//         default:
//             System.out.println("Enjoy ur life");
//         }
//         sc.close();
//     }
// }

import java.util.*;

public class Switch_case {
    public static void main(String[] args) {

        System.out.println("Enter your age:");
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();   // take input

        switch (age) {
            case 18:
                System.out.println("You have become an adult");
                break;

            case 23:
                System.out.println("You are going to join a job");
                break;

            case 60:
                System.out.println("You are going to retire");
                break;

            default:
                System.out.println("Enjoy your life");
        }

        sc.close();
    }
}
