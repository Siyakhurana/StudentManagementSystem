// 
public class method_overloading {

    // static void tellJoke() {
    //     System.out.println("hello");
    // }

    static void foo() {
        System.out.println("Good Morning Bro");
    }

    static void foo(int a,int b){
        System.out.println("Good Morning" + a + "Bro!");
    }


    // static void change(int a){
    //     a = 98;
    // }

    // static void change2(int [] arr){
    //     arr[0] = 98;
    // }

    public static void main(String[] args) {
        // tellJoke();

     // int [] marks  = {52,35,67,78,98};
      //int x = 56;
        // change(x);
        // System.out.println("The value of x after changing is" + x);


//Changing the array
        // int [] marks  = {52,35,67,78,98};
        //      change2(marks);
        // System.out.println("The value of x after changing is" + marks[0]);

        //Method overloading
    foo();
   //oo(a:3000);
//    foo(3000);     // ✅ correct
   foo(2000,1000);


    
    }
}
