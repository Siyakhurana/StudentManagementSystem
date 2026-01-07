public class continue_statement {
    public static void main(String[]args){
         for(int i = 1; i<=5 ; i++){
            if(i==3){
                continue; // skip i is 3
            }

            System.out.println(i);
         }
    }
}
