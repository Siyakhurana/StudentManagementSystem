import java.util.ArrayList;
public class CollectionFramework {
    public static void main(String[] args) {
        
        ArrayList<Integer> L1 = new ArrayList<>();
       // ArrayList<Integer> L2 = new ArrayList<>(initialCapacity:5);

        L1.add(8);
        L1.add(7);
        L1.add(5);
       // System.out.println(L1.clear());
         System.out.println(L1.contains(17));

        System.out.println(L1.contains(7));
        System.out.println(L1.indexOf(5));


        for(int i = 0; i<L1.size(); i++){
            System.out.println(L1.get(i));
            System.out.println(", ");

        }
    }
}
