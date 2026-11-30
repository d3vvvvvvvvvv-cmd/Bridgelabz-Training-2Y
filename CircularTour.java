import java.util.ArrayDeque;
import java.util.Deque;

public class CircularTour {
    public static int findStart(int[] petrol, int[] distance) {
        int n = petrol.length;
        Deque<Integer> queue = new ArrayDeque<>();
        int surplus = 0;
        for (int i = 0; i < 2 * n; i++) {
            queue.offerLast(i);
            surplus += petrol[i % n] - distance[i % n];
            while (surplus < 0 && !queue.isEmpty()) {
                int removed = queue.pollFirst();
                surplus -= petrol[removed % n] - distance[removed % n];
            }
            if (queue.size() == n) {
                return queue.peekFirst();
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println(findStart(petrol, distance));
    }
}
