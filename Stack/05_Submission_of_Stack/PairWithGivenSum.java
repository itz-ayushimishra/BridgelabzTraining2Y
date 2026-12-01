import java.util.*;

public class PairWithGivenSum {
    static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int value : arr) {
            if (seen.contains(target - value)) return true;
            seen.add(value);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 2, 5, 3, 1};
        System.out.println(hasPair(arr, 10)); // true
    }
}
