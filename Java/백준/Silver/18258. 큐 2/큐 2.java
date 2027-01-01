import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    public static void main(String[] args) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            int cnt = Integer.parseInt(br.readLine());

            Deque<Integer> queue = new LinkedList<>();

            StringBuilder sb = new StringBuilder();
            
            for (int i = 0; i < cnt; i++) {
                String temp = br.readLine();
                String[] order = temp.split(" ");
                switch (order[0]) {
                    case "push":
                        queue.add(Integer.parseInt(order[1]));
                        break;

                    case "pop":
                        sb.append(queue.isEmpty()?"-1":queue.poll()).append("\n");
                        break;

                    case "size":
                        sb.append(queue.size()).append("\n");
                        break;

                    case "empty":
                        sb.append(queue.isEmpty() ? "1" : "0").append("\n");
                        break;

                    case "front":
                        sb.append(queue.isEmpty() ? "-1" : queue.peek()).append("\n");
                        break;

                    case "back":
                        sb.append(queue.isEmpty() ? "-1" : queue.peekLast()).append("\n");
                        break;
                }
            }
            System.out.println(sb);
        } catch (Exception e) {

        }
    }
}