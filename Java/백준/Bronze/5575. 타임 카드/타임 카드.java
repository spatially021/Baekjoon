import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<3;i++){
            int start=scan.nextInt()*3600+ scan.nextInt()*60+scan.nextInt();
            int end=scan.nextInt()*3600+ scan.nextInt()*60+scan.nextInt();
            int diff=end-start;

            sb.append(diff/3600).append(" ").append(diff%3600/60).append(" ").append(diff%60).append("\n");

        }

        System.out.println(sb);

    }
}