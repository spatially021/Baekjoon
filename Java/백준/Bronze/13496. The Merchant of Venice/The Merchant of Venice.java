import java.util.*;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt= scan.nextInt();

        for(int i=0;i<cnt;i++){
            int n=scan.nextInt();
            int speed=scan.nextInt();
            int dDAy=scan.nextInt();

            int sum=0;

            for(int j=0;j<n;j++){
                int dis=scan.nextInt();
                int value=scan.nextInt();

                if(dis<=speed*dDAy) sum+=value;
            }

            sb.append("Data Set ").append(i+1).append(":\n");
            sb.append(sum).append("\n").append("\n");
        }


        System.out.println(sb);

    }
}