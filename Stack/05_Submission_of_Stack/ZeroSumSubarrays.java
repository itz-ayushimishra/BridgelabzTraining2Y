import java.util.*;

public class ZeroSumSubarrays {
    static void printAll(int[] arr) {
        Map<Long, List<Integer>> positions = new HashMap<>();
        positions.computeIfAbsent(0L, key -> new ArrayList<>()).add(-1);

        long prefix = 0;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];

            if (positions.containsKey(prefix)) {
                found = true;
                for (int startIndex : positions.get(prefix)) {
                    System.out.println("Indices " + (startIndex + 1) + " to " + i);
                }
            }
            positions.computeIfAbsent(prefix, key -> new ArrayList<>()).add(i);
        }
        if (!found) System.out.println("No zero-sum subarray found.");
    }

    public static void main(String[] args) {
        printAll(new int[]{3, 4, -7, 1, 2, -3, 4});
    }
}
