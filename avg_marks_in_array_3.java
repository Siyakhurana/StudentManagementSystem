public class avg_marks_in_array_3 {
    public static void main(String[] args) {
                float [] marks = {45.67f,34.56f,67.89f,32.8f,21.9f};
                float sum = 0;
                for(float element:marks){
                    sum = sum + element;
                }
                System.out.println("The value of avg marks is " + sum/marks.length);
    }
}
