import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    private static char[][] board;
    private static int N;

    private static int[] DX = new int[]{1, 0, -1, 0};
    private static int[] DY = new int[]{0, 1, 0, -1};
    private static boolean[][] visited;

    private static int counter = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        board = new char[N][N];
        visited = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            board[i] = br.readLine().toCharArray();
        }

        // Normal vision check
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    bfs(board[i][j], i, j, false);
                }
            }
        }

        sb.append(counter).append(" ");

        // Reset visited array
        for (int i = 0; i < N; i++) {
            Arrays.fill(visited[i], false);
        }

        counter = 0;

        // Colorblind vision check
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    bfs(board[i][j], i, j, true);
                }
            }
        }

        sb.append(counter);

        System.out.println(sb);
    }

    private static void bfs(char startColor, int sX, int sY, boolean isColorblind) {
        visited[sX][sY] = true;
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sX, sY});

        boolean isBlind = startColor == 'R' || startColor == 'G';

        while (!queue.isEmpty()) {
            int[] n = queue.poll();
            int x = n[0];
            int y = n[1];

            for (int i = 0; i < 4; i++) {
                int dx = x + DX[i];
                int dy = y + DY[i];

                if (dx >= 0 && dx < N && dy >= 0 && dy < N && !visited[dx][dy] &&
                        (isColorblind ? (isBlind && (board[dx][dy] == 'R' || board[dx][dy] == 'G')||board[dx][dy]==startColor) : (board[dx][dy] == startColor))) {
                    queue.add(new int[]{dx, dy});
                    visited[dx][dy] = true;
                }
            }
        }

        counter++;
    }
}
