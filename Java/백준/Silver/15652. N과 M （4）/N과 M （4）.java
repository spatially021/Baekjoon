import java.util.Scanner;

class Main {

    private static int[] arr;
    private static boolean[] visit;
    private static StringBuilder sb;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        sb = new StringBuilder();

        int N = scan.nextInt(), M = scan.nextInt();
        scan.close();
        arr = new int[M];
        visit = new boolean[N];
        dfs(N, M, 0);
        System.out.println(sb);
    }

    private static void dfs(int N, int M, int depth) {
        if (depth == M) {
            for (int i : arr) {
                sb.append(i).append(" ");
            }
            sb.append("\n");
            return;
        }

        for (int i = 0; i < N; i++) {

            if (depth == 0) {
                arr[depth] = i + 1;
                visit[i] = true;
                dfs(N, M, depth + 1);
                visit[i] = false;
            } else {
                if (arr[depth - 1] <= i + 1) {
                    arr[depth] = i + 1;
                    visit[i] = true;
                    dfs(N, M, depth + 1);
                    visit[i] = false;
                }
            }

        }

    }
}