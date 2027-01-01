import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        int M = scan.nextInt();

        LinkedList<Integer> deque = new LinkedList<>();

        int counter = 0;

        for (int i = 1; i <= N; i++) {
            deque.add(i);
        }

        int[] seq = new int[M];

        for (int i = 0; i < M; i++) {
            seq[i] = scan.nextInt();
        }

        for (int i : seq) {

            int targetIndex = deque.indexOf(i);
            int halfIndex = deque.size() % 2 == 0 ? deque.size() / 2 : deque.size() / 2 + 1;

            if (targetIndex < halfIndex) {
                for (int j = 0; j < targetIndex; j++) {
                    int temp = deque.isEmpty() ? -1 : deque.pollFirst();
                    deque.offerLast(temp);
                    counter++;
                }
            } else {
                for (int j = 0; j < deque.size() - targetIndex; j++) {
                    int temp = deque.pollLast();
                    deque.offerFirst(temp);
                    counter++;
                }
            }

            deque.pollFirst();
        }

        System.out.println(counter);

    }

}