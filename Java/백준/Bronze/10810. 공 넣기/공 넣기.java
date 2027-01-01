import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        int cnt=scan.nextInt();
        
        int[] arr=new int[num];
        Arrays.fill(arr,0);
        
        for(int n=0;n<cnt;n++){
            int s=scan.nextInt();
            int f=scan.nextInt();
            int a=scan.nextInt();
            for(int i=s-1;i<f;i++){
                arr[i]=a;
            }
        }
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<num;i++){
            sb.append(arr[i]).append(" ");
        }
        
        System.out.println(sb);
        
    }
}