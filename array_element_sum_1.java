public class array_element_sum_1 {
    public static void main(String[] args) {
        float [] marks = {45.67f,34.56f,67.89f,32.8f,21.9f};
        float sum = 0;
        for(float elements : marks){
            sum = sum + elements;

        }
        System.out.println(sum);
    }
}
