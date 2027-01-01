import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        String[] input=scan.next().split("");

        int[] num=new int[input.length];

        for(int i=0;i<input.length;i++){
            num[i]=Integer.parseInt(input[i]);
        }

        int[] cnt=new int[10];

        for(int i:num){

            if(i==6){
                cnt[9]++;
            }else{
                cnt[i]++;
            }
        }
        cnt[9]=cnt[9]%2==0?cnt[9]/2:cnt[9]/2+1;
        System.out.println(Arrays.stream(cnt).max().getAsInt());

    }
}