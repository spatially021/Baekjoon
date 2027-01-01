import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        int last=0;
        for(int i=1;i<=cnt;i++){
            sb.append(i).append(" ");
            if(i%6==0) sb.append("Go! ");
            last=i;
        }

        if(last%6!=0) sb.append("Go! ");

        System.out.println(sb);

    }
}