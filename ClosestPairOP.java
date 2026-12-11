
import java.util.*;

public class ClosestPairOP {
    public static void main(String[] args) {

        int[] arr = {10, 22, 28, 29, 30, 40};
        int k = 54;

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        int minDiff = Integer.MAX_VALUE;
        int first = 0;
        int second = 0;

        while (left < right) {

            int sum = arr[left] + arr[right];
            int diff = Math.abs(sum - k);

            if (diff < minDiff) {
                minDiff = diff;
                first = arr[left];
                second = arr[right];
            }

            if (sum < k) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(first + " + " + second +
                           " = " + (first + second));
    }
}
