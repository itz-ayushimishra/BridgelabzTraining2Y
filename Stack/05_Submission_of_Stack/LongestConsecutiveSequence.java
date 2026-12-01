import java.util.*;

public class LongestConsecutiveSequence {
    static int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int value : nums) values.add(value);

        int best = 0;
        for (int value : values) {
            if (value == Integer.MIN_VALUE || !values.contains(value - 1)) {
                int current = value;
                int length = 1;
                while (current != Integer.MAX_VALUE && values.contains(current + 1)) {
                    current++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
    }
}
