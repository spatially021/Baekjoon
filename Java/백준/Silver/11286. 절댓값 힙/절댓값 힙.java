import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int cnt = scan.nextInt();

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                int diff=Math.abs(o1)-Math.abs(o2);
                if (diff == 0) return o1-o2;
                else return diff;
            }
        });

        for (int q = 0; q < cnt; q++) {
            int input = scan.nextInt();
            if (input == 0) {
                sb.append(priorityQueue.isEmpty() ? 0 : priorityQueue.poll()).append("\n");
            } else {
                priorityQueue.add(input);
            }
        }

        System.out.println(sb);

    }


}