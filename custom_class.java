

class Employee{
    int id;
    String name;
    int salary;
    public void printDetails(){
        System.out.println("My id is  " + id);
        System.out.println("and my name is"+name);
    }  
    public int getSalary(){
        return salary;
    }
}

public class custom_class {
    public static void main(String[] args) {
        
        System.out.println("This is our custom class");
        Employee harry = new Employee();// Instantiating a new Employee object
           Employee john = new Employee();
        //Setting Attributes
        harry.id = 56;
        harry.name = "Ram";
        harry.salary = 89765;
      john.id = 45;
      john.name = "codewithharry";
      john.salary = 90758;
        //Printing attributes
        // System.out.println(harry.id);
        // System.out.println(harry.name);

       harry.printDetails();
       john.printDetails();
       int salary = john.getSalary();
       System.out.println(salary);
}
}
