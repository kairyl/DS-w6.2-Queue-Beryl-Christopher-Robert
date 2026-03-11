import java.util.*;

public class Question1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        List<Letter> pending = new ArrayList<>();
        List<Letter> queued = new ArrayList<>();
        List<Letter> sent = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] input = scanner.nextLine().split(" ");
            pending.add(new Letter(input[0], Integer.parseInt(input[1]), Integer.parseInt(input[2])));
        }

        int time = 1;
        while (sent.size() < n) {
            
            for (int i = pending.size() - 1; i >= 0; i--) {
                if (pending.get(i).priority == time) {
                    queued.add(pending.get(i));
                    pending.remove(i);
                }
            }

            for (int i = queued.size() - 1; i >= 0; i--) {
                Letter l = queued.get(i);
                l.duration--;
                if (l.duration == 0) {
                    sent.add(l);
                    queued.remove(i);
                }
            }

            System.out.print(time + " ");
            
            for (Letter l : pending) System.out.print(l.name + " ");
            System.out.print("| ");

            for (Letter l : queued) System.out.print(l.name + " ");
            System.out.print("| ");

            for (Letter l : sent) System.out.print(l.name + " ");
            
            System.out.println();

            time++;
        }
        scanner.close();
    }
}

class Letter {
    String name;
    int duration, priority;
    public Letter(String n, int d, int p) {
        this.name = n;
        this.duration = d;
        this.priority = p;
    }
}