
// import java.lang.classfile.TypeAnnotation;

class Phone{
    public void greet(){
        System.out.println("Good Morning");
    }

    public void name(){
        System.out.println("My name is java");
    }
    public void on(){
        System.out.println("Turning of phone");
    }
}
class SmartPhone extends Phone{
    public void swagat(){
      System.out.println("Apka swagat haii");

    }

    public void name(){
        System.out.println("My name is java in class two");

    }

    public void on(){
        System.out.println("Turning of smartphones");
    }
}

public class dynamic_method_dispatch {
    public static void main(String[] args) {
      Phone obj = new SmartPhone(); //allowd
   // SmartPhones obj2 = new Phones();//Not allowed

      obj.greet();
    //obj.name();
      obj.on();
    }
}
