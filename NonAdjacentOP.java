
public class NonAdjacentOP {
    public static void main(String[] args) {

        int[] arr = {3, 2, 7, 10};

        int prev2 = 0;
        int prev1 = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int take = arr[i] + prev2;
            int notTake = prev1;

            int current = Math.max(take, notTake);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println(prev1);
    }
}
