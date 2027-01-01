import java.util.*;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int cnt = scan.nextInt();

        for (int i = 0; i < cnt; i++) {

            sb.append(scan.next()).append(" ");

            int a=scan.nextInt();
            int b=scan.nextInt();
            int c=scan.nextInt();

            sb.append(a+b+c).append(" ");

            if(a+b+c<55) sb.append("FAIL");
            else{
                if(a<35*0.3f||b<25*0.3f||c<40*0.3f) sb.append("FAIL");
                else sb.append("PASS");
            }

            sb.append("\n");

        }

        System.out.println(sb);

    }
}