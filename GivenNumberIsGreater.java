import java.util.*;
public class GivenNumberIsGreater{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int givenNumber = 10;

        System.out.println("Enter a number");
        int num = sc.nextInt();

        if(givenNumber>num){
            System.out.println("Given number is greater");

        }
        else{
            System.out.println("Given no. is not greater");
        }
    }
}
