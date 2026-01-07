class MyEmployee{
    private int id;
    private String name;

    public String getName(){
        return name;
    }

    public void setName(String n){
        this.name = n;
    }
    public void setId(int i){
        this.id = i;
    }
    public int getId(){
        return id;
    }
}

class Circle{
    
}
public class getter_setter {
    public static void main(String[] args) {
     
        MyEmployee harry = new MyEmployee();
        harry.setName("SiyaKhurana");
        System.out.println(harry.getName());
    }
}
