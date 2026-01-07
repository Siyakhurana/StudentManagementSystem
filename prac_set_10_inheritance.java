class Circle{
    public int radius;

    Circle(int r){
        System.out.println(" I am circle parameterized constructor");
        this.radius = r;
    }
    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}

class Cyclinder1 extends Circle{
    public int height;
 Cyclinder1(int r , int h){
    super(r);
    System.out.println("I am cyclinder1 parameterized constructor");
    this.height = h ;
 }
 
// public int height;
 public double volume(){
    return Math.PI*this.radius*this.radius*this.height;
 }
}



public class prac_set_10_inheritance {
    public static void main(String[] args) {
        Cyclinder1 obj = new Cyclinder1(5,10);

        System.out.println(obj.area());
        System.out.println(obj.volume());

    }
}
