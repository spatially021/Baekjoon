import java.util.*;

public class Main {


    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();
        HashSet<Integer> set=new HashSet<>();

        int N=scan.nextInt();

        for(int i=0;i<N;i++){
            set.add(scan.nextInt());
        }

        int M=scan.nextInt();

        for(int i=0;i<M;i++){
            sb.append(set.contains(scan.nextInt())?1:0).append("\n");
        }

        System.out.println(sb);

    }


}