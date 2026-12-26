import java.util.*;

public class BreadQueueDemo {
    public static int serveFIFO(int[] requests, int stock) {
        Queue<Integer> q = new LinkedList<>();
        for (int r : requests) q.add(r);
        int served = 0;
        while (!q.isEmpty() && stock >= q.peek()) {
            stock -= q.poll();
            served++;
        }
        return served;
    }

    public static int serveMaxPeople(int[] requests, int stock) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int r : requests) pq.add(r);
        int served = 0;
        while (!pq.isEmpty() && stock >= pq.peek()) {
            stock -= pq.poll();
            served++;
        }
        return served;
    }

    public static void main(String[] args) {
        int[] requests = {5, 2, 1, 3, 2};
        int stock = 6;
        System.out.println("FIFO served: " + serveFIFO(requests, stock));
        System.out.println("Max served (PriorityQueue): " + serveMaxPeople(requests, stock));
    }
}
