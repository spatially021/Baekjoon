import java.util.*;

public class Main {

    private static int N;

    private static boolean[][] graph;
    private static boolean[][] visited;

    private static PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

    private static final int[] DX = new int[]{1, 0, -1, 0};
    private static final int[] DY = new int[]{0, 1, 0, -1};

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        N = scan.nextInt();

        graph = new boolean[N][N];
        visited = new boolean[N][N];


        for (int i = 0; i < N; i++) {
            char[] c = scan.next().toCharArray();
            for (int j = 0; j < N; j++) {
                graph[i][j] = c[j] == '1';
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (graph[i][j] && !visited[i][j]) {
                    bfs(i, j);
                }
            }
        }


        sb.append(priorityQueue.size()).append("\n");

        while (!priorityQueue.isEmpty()) {
            sb.append(priorityQueue.poll()).append("\n");

        }

        System.out.println(sb);

    }

    private static void bfs(int x, int y) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{x, y});
        visited[x][y] = true;

        int counter = 1;

        while (!queue.isEmpty()) {
            int[] vector = queue.poll();

            for (int i = 0; i < 4; i++) {
                int dx = DX[i] + vector[0];
                int dy = DY[i] + vector[1];

                if (dx >= 0 && dx < N && dy >= 0 && dy < N && !visited[dx][dy] && graph[dx][dy]) {

                    queue.add(new int[]{dx, dy});
                    visited[dx][dy] = true;
                    counter++;
                }

            }
        }

        priorityQueue.add(counter);

    }

}