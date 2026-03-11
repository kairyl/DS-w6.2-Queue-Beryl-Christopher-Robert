import java.util.*;

class Visitor {
    String name;
    int money;

    public Visitor(String name, int money) {
        this.name = name;
        this.money = money;
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }
}

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        String[] nameInput = sc.nextLine().split(" ");
        
        String[] moneyInput = sc.nextLine().split(" ");

        List<Visitor> queue = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = nameInput[i].trim();
            int money = Integer.parseInt(moneyInput[i].trim());

            // Kondisi Khusus: Kick Jeff out!
            if (name.equalsIgnoreCase("Jeff")) {
                continue;
            }

            queue.add(new Visitor(name, money));
        }

        // Sorting: Kaya (Besar) ke Miskin (Kecil)
        Collections.sort(queue, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor v1, Visitor v2) {
                // v2 - v1 untuk urutan menurun (Descending)
                return Integer.compare(v2.getMoney(), v1.getMoney());
            }
        });

        List<String> resultNames = new ArrayList<>();
        for (Visitor v : queue) {
            resultNames.add(v.getName());
        }

        System.out.println(resultNames.toString());
        
        sc.close();
    }
}