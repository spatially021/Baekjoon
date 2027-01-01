import java.util.*;

public class Main {

    private static int N;
    private static boolean[][] result;
    private static Node[] nodes;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        N = scan.nextInt();
        nodes = new Node[N];
        result = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            nodes[i] = new Node(N);
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                boolean connected = scan.nextInt() == 1;
                if (connected) {
                    nodes[i].add(j);
                }
            }
        }

        for(int i=0;i<N;i++){
            bfs(i);
        }

        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                sb.append(result[i][j]?1:0).append(" ");
            }
            sb.append("\n");
        }

        System.out.println(sb);

    }

    private static class Node {
        HashMap<Integer, Boolean> connected = new HashMap<>();

        public Node(int N) {
            for (int i = 0; i < N; i++) {
                connected.put(i, false);
            }
        }

        public void add(int i) {
            connected.put(i, true);
        }

        public HashMap<Integer, Boolean> getConnected() {
            return connected;
        }
    }

    private static void bfs(int start) {

        boolean[] visited = new boolean[N];

        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int n = queue.poll();
            for (int i = 0; i < N; i++) {
                if (nodes[n].getConnected().get(i)&&!visited[i]){
                    queue.add(i);
                    visited[i]=true;
                }
            }
        }

        if (N >= 0) System.arraycopy(visited, 0, result[start], 0, N);

    }

}