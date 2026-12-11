
public class MinLengthSubarray {
    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;

        int left = 0;
        int sum = 0;

        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            while (sum >= k) {

                int length = right - left + 1;

                minLength = Math.min(minLength, length);

                sum -= arr[left];
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println(0);
        } else {
            System.out.println(minLength);
        }
    }
}
