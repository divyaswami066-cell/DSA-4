public class MinDistanceBF {
    public static void main(String[] args) {

        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int x = 5;
        int y = 6;

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {

                for (int j = 0; j < arr.length; j++) {

                    if (arr[j] == y) {

                        int distance = Math.abs(i - j);

                        if (distance < min) {
                            min = distance;
                        }
                    }
                }
            }
        }

        System.out.println(min);
    }
}