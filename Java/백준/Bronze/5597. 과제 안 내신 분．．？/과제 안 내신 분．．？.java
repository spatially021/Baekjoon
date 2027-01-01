import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        Boolean[] arr=new Boolean[30];
        
        Arrays.fill(arr,false);
        
        for(int i=0;i<28;i++){
            arr[scan.nextInt()-1]=true;
        }
        
        for(int i=0;i<30;i++){
            if(!arr[i]) System.out.println(i+1);
        }
        
    }
}