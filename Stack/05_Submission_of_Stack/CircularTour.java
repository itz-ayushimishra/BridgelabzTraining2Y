public class CircularTour {
    // petrol[i] is fuel available; distance[i] is fuel needed to reach next pump.
    // Returns the zero-based starting pump, or -1 if no tour is possible.
    static int findStart(int[] petrol, int[] distance) {
        if (petrol.length != distance.length || petrol.length == 0) return -1;

        int start = 0, current = 0, total = 0;
        for (int i = 0; i < petrol.length; i++) {
            int gain = petrol[i] - distance[i];
            current += gain;
            total += gain;

            if (current < 0) {
                start = i + 1;
                current = 0;
            }
        }
        return total >= 0 && start < petrol.length ? start : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println(findStart(petrol, distance));
    }
}
