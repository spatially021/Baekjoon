import java.util.*;

public class Main {

    static char[][] stars;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int N=scan.nextInt();

        stars=new char[N][N];
        remove(0,0,N,false);

        for(char[] C:stars){
            for(char c:C){
                sb.append(c);
            }
            sb.append("\n");
        }

        System.out.println(sb);

    }

    private static void remove(int x, int y, int N, boolean blank) {

        if(blank){
            for(int i=x;i<x+N;i++){
                for(int j=y;j<y+N;j++){
                    stars[i][j]=' ';
                }
            }
            return;
        }

        if(N==1){
            stars[x][y]='*';
            return;
        }


        int size = N / 3;
        int count = 0;
        for (int i = x; i < x + N; i += size) {
            for (int j = y; j < y + N; j += size) {
                count++;
                if (count == 5) {
                    remove(i, j, size, true);
                } else {
                    remove(i, j, size, false);
                }
            }
        }

    }

}