public class element_is_present_or_not_2 {
    public static void main(String[] args) {
        
        float [] marks = {45.67f,34.56f,67.89f,32.8f,21.9f};

        float num = 45.67f;
        boolean isInArray = false;
        for(float element:marks){
            if(num==element){
                isInArray = true;
                break;
            }
        }
        if(isInArray){
            System.out.println("The value is present in an array");

        }
        else{
            System.out.println("Not present in an array");
        }

    }
}
