
public class MaxSumRectangle {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, -1},
            {-3, 4, 5},
            {2, -1, 3}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        int maxSum = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {

            int[] temp = new int[rows];

            for (int right = left; right < cols; right++) {

                for (int i = 0; i < rows; i++) {
                    temp[i] += arr[i][right];
                }

                int currentSum = temp[0];
                int bestSum = temp[0];

                for (int i = 1; i < rows; i++) {

                    currentSum = Math.max(
                        temp[i], currentSum + temp[i]
                    );

                    bestSum = Math.max(bestSum, currentSum);
                }

                maxSum = Math.max(maxSum, bestSum);
            }
        }

        System.out.println(maxSum);
    }
}
