import java.util.*;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        java.util.Queue<String> nameQueue = new LinkedList<>();
        java.util.Queue<Integer> chanceQueue = new LinkedList<>();

        String[] names = sc.nextLine().trim().split(" ");
        String[] chances = sc.nextLine().trim().split(" ");

        for (int i = 0; i < n; i++) {
            nameQueue.offer(names[i]);
            chanceQueue.offer(Integer.parseInt(chances[i]));
        }

        while (!nameQueue.isEmpty()) {
            String name = nameQueue.poll();
            int chance = chanceQueue.poll() - 1;

            if (chance > 0) {
                System.out.println(name + "|Try Again|" + chance);
                nameQueue.offer(name);
                chanceQueue.offer(chance);
            } else {
                System.out.println(name + "|Get Out|0");
            }
        }
    }
}