import java.util.*;

public class Main {

    private static int N;
    private static int M;

    private static boolean[][] graph;
    private static int[][] result;

    private static final int[] DX=new int[]{1,0,-1,0};
    private static final int[] DY=new int[]{0,1,0,-1};

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        N=scan.nextInt();
        M=scan.nextInt();

        graph=new boolean[N][M];
        result=new int[N][M];

        scan.nextLine();

        for(int i=0;i<N;i++){
            char[] s=scan.nextLine().toCharArray();
            Arrays.fill(result[i],-1);
            for(int j=0;j<M;j++){
                graph[i][j]=s[j]=='1';
            }
        }

        bfs();

        System.out.println(result[N-1][M-1]);

    }

    private static void bfs(){
        Queue<int[]> queue=new LinkedList<>();
        queue.add(new int[]{0,0});

        result[0][0]=1;

        while (!queue.isEmpty()){
            int[] vector=queue.poll();
            for(int i=0;i<4;i++){

                int dx=vector[0]+DX[i];
                int dy=vector[1]+DY[i];

                if(dx>=0&&dx<N&&dy>=0&&dy<M&&result[dx][dy]==-1&&graph[dx][dy]){
                    queue.add(new int[]{dx,dy});
                    result[dx][dy]=result[vector[0]][vector[1]]+1;
                }

            }
        }
    }

}