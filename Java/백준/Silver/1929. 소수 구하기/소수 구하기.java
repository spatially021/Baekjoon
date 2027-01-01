import java.util.*;

public class Main {


    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int start=scan.nextInt();
        int end=scan.nextInt();

        boolean[] arr=new boolean[end+1];
        Arrays.fill(arr,true);

        arr[0]=false;
        arr[1]=false;

        for(int i=2;i*i<=end;i++){
            if(arr[i]){
                for(int j=i*i;j<=end;j+=i){
                    arr[j]=false;
                }
            }
        }

        for(int i=start;i<=end;i++){
            if(arr[i]) sb.append(i).append("\n");
        }

        System.out.println(sb);
    }


}