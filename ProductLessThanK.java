
public class ProductLessThanK {
    public static void main(String[] args) {

        int[] arr = {10, 5, 2, 6};
        int k = 100;

        if (k <= 1) {
            System.out.println(0);
            return;
        }

        int left = 0;
        long product = 1;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            product *= arr[right];

            while (product >= k) {
                product /= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        System.out.println(count);
    }
}
