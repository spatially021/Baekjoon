import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        for(int i=0;i<cnt;i++){
            sb.append((scan.nextInt()*scan.nextInt())/2).append("\n");
        }

        System.out.println(sb);

    }

}