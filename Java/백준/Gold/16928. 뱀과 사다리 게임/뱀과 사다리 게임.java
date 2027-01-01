import java.util.*;

public class Main {

    private static int[] counter = new int[101];
    private static HashMap<Integer, Integer> map;

    private static int[] moveTo = new int[]{1, 2, 3, 4, 5, 6};

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        int M = scan.nextInt();

        map = new HashMap<>();

        for (int i = 0; i < N + M; i++) {
            map.put(scan.nextInt(), scan.nextInt());
        }

        bfs();

        System.out.println(counter[100]);

    }

    private static void bfs() {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 2; i <= 7; i++) {
            queue.add(i);
            counter[i] = 1;
        }

        while (!queue.isEmpty()) {

            int n = queue.poll();

            if (map.get(n) != null) {

                int moved = map.get(n);

                if ((counter[moved] == 0 || counter[n] < counter[moved])) {
                    queue.add(moved);
                    counter[moved]=counter[n];
                }

            } else {
                for (int i = 0; i < 6; i++) {

                    int moved = n + moveTo[i];

                    if (moved <= 100 && (counter[moved] == 0 || counter[n] + 1 <= counter[moved])) {
                        queue.add(moved);
                        counter[moved]=counter[n]+1;
                    }
                }
            }

        }

    }

}
