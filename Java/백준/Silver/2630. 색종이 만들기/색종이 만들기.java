import java.util.*;

public class Main {

    private static boolean[][] board;
    private static int white=0;
    private static int blue=0;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N=scan.nextInt();

        board=new boolean[N][N];

        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                board[i][j]=scan.nextInt()==1;
            }
        }

        checker(N,0,0);
        System.out.printf("%d\n%d",white,blue);
    }

    private static void checker(int depth,int startX,int startY){
        final boolean color=board[startX][startY];
        if(depth==1){
            if(color) blue++;
            else white++;
            return;
        }
        for(int i=startX;i<startX+depth;i++){
            for(int j=startY;j<startY+depth;j++){
                if(board[i][j]!=color){
                    checker(depth/2,startX,startY);
                    checker(depth/2,startX+depth/2,startY);
                    checker(depth/2,startX,startY+depth/2);
                    checker(depth/2,startX+depth/2,startY+depth/2);
                    return;
                }
            }
        }

        if(color) blue++;
        else white++;

    }

}