import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        int[] num=new int[cnt];
        if(cnt==1){
            int temp=scan.nextInt();
            System.out.println(temp*temp);
        }else{
            for(int i=0;i<cnt;i++){
                num[i]=scan.nextInt();
            }
            
            Arrays.sort(num);
    
            System.out.println(num[0]*num[cnt-1]);
        }

        scan.close();
        
    }
}