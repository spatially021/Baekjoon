import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt= scan.nextInt();

        int[] pos=new int[cnt+1];
        int[] ans=new int[cnt+1];

        for(int i=1;i<cnt+1;i++){
            pos[i]=scan.nextInt();
        }

        for(int i=1;i<cnt+1;i++){
            int j=1;
            while(true){
                if(pos[i]==0&&ans[j]==0){
                    ans[j]=i;
                    break;
                }else if(ans[j]==0) pos[i]--;
                j++;
            }
        }

        for(int i=1;i<cnt+1;i++){
            sb.append(ans[i]).append(" ");
        }

        System.out.println(sb);

    }

}
