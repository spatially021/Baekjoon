import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        int[] arr=new int[cnt];
        for(int i=0;i<cnt;i++){
            arr[i]=scan.nextInt();
        }
        scan.close();
        
        Arrays.sort(arr);
        int sum=0;
        for(int i=0;i<cnt;i++){
            sum+=arr[i]*(cnt-i);
        }
        
        System.out.println(sum);
        
    }
}