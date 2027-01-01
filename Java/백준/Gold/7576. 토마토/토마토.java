import java.util.*;

public class Main {

    private static int[][] graph;
    private final static int[] dx = new int[]{1, 0, -1, 0};
    private final static int[] dy = new int[]{0, 1, 0, -1};
    private static Queue<int[]> queue;
    private static int N;
    private static int M;
    private static int[][] len;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        M = scan.nextInt();
        N = scan.nextInt();

        graph = new int[N][M];
        len=new int[N][M];

        queue = new LinkedList<>();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                int input = scan.nextInt();
                graph[i][j] = input;
                if (input == 1) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        bfs();

        boolean succeed=true;

        Loop1:
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if(graph[i][j]==0){
                    succeed=false;
                    break Loop1;
                }
            }
        }

        System.out.println(succeed?Arrays.stream(len).parallel().flatMapToInt(Arrays::stream).summaryStatistics().getMax():-1);

    }

    private static void bfs() {

        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            for(int i=0;i<4;i++){
                int nx = temp[0] + dx[i];
                int ny = temp[1] + dy[i];
                if(nx>=0&&nx<N&&ny>=0&&ny<M&&graph[nx][ny]==0){
                    graph[nx][ny]=1;
                    queue.add(new int[]{nx,ny});
                    len[nx][ny]=len[temp[0]][temp[1]]+1;
                }
            }


        }
    }

}