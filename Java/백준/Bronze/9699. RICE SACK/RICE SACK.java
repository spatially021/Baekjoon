import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        for(int i=0;i<cnt;i++){
            int[] arr=new int[5];
            for(int j=0;j<5;j++){
                arr[j]=scan.nextInt();
            }
            Arrays.sort(arr);
            sb.append("Case #").append(i+1).append(": ").append(arr[4]).append("\n");

        }

        System.out.println(sb);

    }

}