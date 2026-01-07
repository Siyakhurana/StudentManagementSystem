
// import java.awt.Rectangle;

// class Cyclinder{
//     private int radius ;

//     public int getRadius(){
//         return radius;
//     }
//     public void setRadius(int radius){
//         this.radius = radius;
//     }
//     private int height;

//     public int getHeight(){
//         return height;
//     }
//     public void setHeight(int height){
//         this.height = height;
//     }
    //problem 2

    // public double surfaceArea(){
    //     return 2*3.14*radius*radius + 2*radius*height*3.14;
    // }
 
    // public double volume(){
    //     return 3.14*radius*radius*height;
    // }
    //constructor problem 3
    // public Cyclinder(int radius , int height){
    //     this.radius = radius;
    //     this.height = height;
    // }
    class Rectangle{
        private int length;
        private int breadth;

        public Rectangle() {
            this.length = 4;
            this.breadth = 5;

        }
        public Rectangle(int length , int breadth){
            this.length = length ;
            this.breadth = breadth;
        }
    
    public int getLength(){
        return length;
    }
    public int getBreadth(){
        return breadth;
    }


}



public class prac_set_9 {
    public static void main(String[] args) {
      //Cyclinder myCyclinder = new Cyclinder(9,12);
        // int n = myCyclinde
      //myCyclinder.setHeight(12);
    //     System.out.println(myCyclinder.getHeight());
    //     myCyclinder.setRadius(9);
    //     System.out.println(myCyclinder.getRadius());
    //     //2
    //    System.out.println(myCyclinder.surfaceArea());
    //     System.out.println(myCyclinder.volume());

        //    Rectangle r = new Rectangle();
        //   Rectangle r = new Rectangle();
        //    System.out.println(r.getLength());
        //    System.out.println(r.getBreadth());

        Rectangle r = new Rectangle();
        System.out.println(r.getLength());
        System.out.println(r.getBreadth());



    }
}
