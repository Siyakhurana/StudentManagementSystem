class Circle{
    int radius;

    public void setRadius(int r){
        radius = r;
    }

    public double  area(){
        return 3.14 * radius * radius;
    }
    public double  perimeter() {
        return 2 * 3.14 * radius;
       
        
    }
}



public class HW {
     public static void main(String[] args) {
          Circle c = new Circle();
          c.setRadius(4);

          System.out.println(c.area());
          System.out.println(c.perimeter());
     }
}
