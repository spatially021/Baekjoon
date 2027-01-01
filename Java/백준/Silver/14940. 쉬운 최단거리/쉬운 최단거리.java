import java.util.*;

public class Main {

    private static final int[] DX=new int[]{1,0,-1,0};
    private static final int[] DY=new int[]{0,1,0,-1};
    private static boolean[][] visited;
    private static int[][] result;
    private static int N;
    private static int M;
    private static int[][] graph;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        N=scan.nextInt();
        M=scan.nextInt();

        graph =new int[N][M];
        visited=new boolean[N][M];
        result=new int[N][M];

        int startX=-1;
        int startY=-1;

        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                int temp=scan.nextInt();
                graph[i][j]=temp;
                if(temp==2){
                    startX=i;
                    startY=j;
                }
            }
        }

        bfs(startX,startY);

        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                sb.append((visited[i][j]||graph[i][j]==0)?result[i][j]:-1).append(" ");
            }
            sb.append("\n");
        }

        System.out.println(sb);

    }

    private static void bfs(int x,int y){

        Queue<int[]> queue=new LinkedList<>();
        queue.add(new int[]{x,y});
        visited[x][y]=true;

        while (!queue.isEmpty()){
            int[] temp=queue.poll();
            for (int i = 0; i < 4; i++) {
                int nx = temp[0] + DX[i];
                int ny = temp[1] + DY[i];
                if (nx >= 0 && nx < N && ny >= 0 && ny < M) {
                    if (!visited[nx][ny] && graph[nx][ny] == 1) {
                        visited[nx][ny] = true;
                        result[nx][ny] = result[temp[0]][temp[1]] + 1;
                        queue.add(new int[]{nx, ny});
                    }
                }
            }
        }


    }


}