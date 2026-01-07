//problem 1
// class Employee1 {

//     int salary;
//     String name;

//     public int getSalary() {   // ✅ fixed
//         return salary;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String n) {
//         name = n;
//     }
// }
//problem 2
// class CellPhones{
//     public void ring(){
//         System.out.println("Ringing");
//     }
//     public void vibrate(){
//         System.out.println("Vibrating");

//     }
//     public void callFriend(){
//         System.out.println("Calling aditya");
//     }
        
//     }

//problem 3
class Square{
    int side;
}


public class ch8ps_oops {

    public static void main(String[] args) {
//problem 1
        // Employee1 hero = new Employee1();
        // hero.setName("Siya");
        // hero.salary = 233;

        // System.out.println(hero.getSalary());
        // System.out.println(hero.getName());
//problem 2
//    7s asus = new CellPhones();
//    asus.callFriend();
//    asus.vibrate();
//    asus.ring();

//problem 3
class Square {

    int side;

    // Method to initialize side
    public void setSide(int s) {
     side = s;
    }

    // Method to calculate area
    public int area() {
        return side * side;
    }

    // Method to calculate perimeter
    public int perimeter() {
        return 4 * side;
    }
}
//blic class SquareDemo {

   //ublic static void main(String[] args) {

        Square sq = new Square();
        sq.setSide(5);

        System.out.println("Area of square: " + sq.area());
        System.out.println("Perimeter of square: " + sq.perimeter());
    }
}


    



