import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        for(int i=0;i<cnt;i++){
            int input= scan.nextInt();
            sb.append("=".repeat(Math.max(0, input)));
            sb.append("\n");

        }

        System.out.println(sb);

    }

}