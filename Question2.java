import java.util.*;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        boolean isStack = true, isQueue = true, isPQ = true;

        Stack<Integer> stack = new Stack<>();
        java.util.Queue<Integer> queue = new LinkedList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            int op = sc.nextInt(), val = sc.nextInt();

            if (op == 1) {
                stack.push(val);
                queue.offer(val);
                pq.offer(val);
            } else {
                if (isStack && (stack.isEmpty() || !stack.pop().equals(val))) isStack = false;
                if (isQueue && (queue.isEmpty() || !queue.poll().equals(val))) isQueue = false;
                if (isPQ && (pq.isEmpty() || !pq.poll().equals(val))) isPQ = false;
            }
        }

        int count = (isStack ? 1 : 0) + (isQueue ? 1 : 0) + (isPQ ? 1 : 0);

        if (count == 0) System.out.println("tidak ada");
        else if (count > 1) System.out.println("tidak yakin");
        else if (isStack) System.out.println("stack");
        else if (isQueue) System.out.println("queue");
        else System.out.println("priority queue");
    }
}