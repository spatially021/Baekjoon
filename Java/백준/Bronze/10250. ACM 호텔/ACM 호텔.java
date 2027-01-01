import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();
        for(int q=0;q<cnt;q++){
            int H=scan.nextInt(),W=scan.nextInt(),N=scan.nextInt();

            int floor=N%H==0?H:N%H;
            int room=N%H==0?N/H:N/H+1;

            sb.append(floor).append(room>9?room:"0"+room).append("\n");
        }

        System.out.println(sb);

    }
}