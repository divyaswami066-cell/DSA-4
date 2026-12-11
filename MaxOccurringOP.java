
import java.util.*;

public class MaxOccurringOP {
    public static void main(String[] args) {

        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequencies
        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Step 2: Find maximum frequency
        int maxFreq = 0;
        int answer = Integer.MAX_VALUE;

        for (int key : map.keySet()) {

            int freq = map.get(key);

            if (freq > maxFreq ||
                (freq == maxFreq && key < answer)) {

                maxFreq = freq;
                answer = key;
            }
        }

        System.out.println(answer);
    }
}
