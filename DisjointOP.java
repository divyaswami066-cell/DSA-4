
import java.util.*;

public class DisjointOP {
    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        HashSet<Integer> set = new HashSet<>();

        for (int x : arr1) {
            set.add(x);
        }

        boolean disjoint = true;

        for (int x : arr2) {

            if (set.contains(x)) {
                disjoint = false;
                break;
            }
        }

        System.out.println(disjoint);
    }
}
