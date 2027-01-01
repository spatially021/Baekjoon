import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int cnt = scan.nextInt();

        for (int q = 0; q < cnt; q++) {

            int N=scan.nextInt();
            int M=scan.nextInt();
            int K=scan.nextInt();

            Board board=new Board(N,M,K);

            for(int i=0;i<K;i++){
                board.pos[i]=new Board.vector(scan.nextInt(),scan.nextInt());
                board.cabbage[board.pos[i].x][board.pos[i].y]=true;
            }

            int counter=0;

            for(Board.vector v:board.pos){
                if(!board.check[v.x][v.y]){
                    counter++;
                    check(board,v);
                }
            }

            sb.append(counter).append("\n");

        }

        System.out.println(sb);

    }

    private static class Board {
        boolean[][] cabbage;
        boolean[][] check;

        vector[] pos;

        public static class vector{
            int x,y;
            vector(int x,int y){
                this.x=x;
                this.y=y;
            }
        }

        Board(int N,int M,int K){
            cabbage=new boolean[N][M];
            check=new boolean[N][M];
            pos=new vector[K];
        }
    }

    private static void check(Board board,Board.vector v){
        board.check[v.x][v.y]=true;
        if(v.x-1>=0) {
            if(board.cabbage[v.x-1][v.y]&&!board.check[v.x-1][v.y]){
                check(board,new Board.vector(v.x-1, v.y));
            }
        }
        if(v.y-1>=0) {
            if(board.cabbage[v.x][v.y-1]&&!board.check[v.x][v.y-1]){
                check(board,new Board.vector(v.x, v.y-1));
            }
        }
        if(v.x+1<board.check.length) {
            if(board.cabbage[v.x+1][v.y]&&!board.check[v.x+1][v.y]){
                check(board,new Board.vector(v.x+1, v.y));
            }
        }
        if(v.y+1<board.check[0].length) {
            if(board.cabbage[v.x][v.y+1]&&!board.check[v.x][v.y+1]){
                check(board,new Board.vector(v.x, v.y+1));
            }
        }
    }


}