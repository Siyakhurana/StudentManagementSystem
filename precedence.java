public class precedence {
    public static void main(String[] args) {
        int a = 6*5-34/2;
        //30-17 = 13
        //* highest precendence goes to * and / .they are then evaluated on the basis of left to rt associativity
        System.out.println(a);
        int b = 6/5-34*2;
        //1-68=-67
        System.out.println(b);

        //quick quiz
        int x = 5;
        int y = 1;

        int k = x * y/2;
        System.out.println(k);

        // int a = 4;
        // int b = 3;
        // int c = 2;
        //int k = b*b - (a*c*4)/(2*a*c);
        //stem.out.println(k);


    }
}
