import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int T=scan.nextInt();

        loop1:
        for(int t=0;t<T;t++){

            int M=scan.nextInt();
            int N=scan.nextInt();
            int x=scan.nextInt()-1;
            int y=scan.nextInt()-1;

            for(int i=x;i<(N*M);i+=M){
                if(i%N==y){
                    sb.append(i+1).append("\n");
                    continue loop1;
                }
            }

            sb.append("-1\n");
        }

        System.out.println(sb);


    }

}