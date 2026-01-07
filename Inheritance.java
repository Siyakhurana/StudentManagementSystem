 class Base{
   int x;
   
   public int getX(){
    return x;
   }
   public void setX(int x){
    System.out.println("I am in base and setting x now");
    this.x = x;
   }
   public void printMe(){
    System.out.println("I am a constructor");
   }
}

class Derived extends Base{
  //int x;
    int y;

    public int getY(){
        return y;
    }

    public void setY(){
        this.y=y;
    }
}



public class Inheritance {
    public static void main(String[] args) {
        //creating an obj of derived class
       Derived d = new Derived();
       d.setX(23);
       System.out.println(d.getX());

       //Creating an obj of base class
       //base class mai hum set or get y use nhi kar shakthe
       Base b = new Base();
       b.setX(56);
       System.out.println(b.getX());
        
    }
}
