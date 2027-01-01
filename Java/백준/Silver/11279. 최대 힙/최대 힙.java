import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int N = scan.nextInt();

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < N; i++) {
            int num = scan.nextInt();
            priorityQueue.add(num);
            if (num == 0) sb.append(priorityQueue.poll()).append("\n");
        }

        System.out.println(sb);

    }
}