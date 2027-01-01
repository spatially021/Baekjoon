import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        Stack<Integer> stack=new Stack<>();
        
        
        for(int i=0;i<cnt;i++){
            int in=scan.nextInt();
            if(in==0) stack.pop();
            else stack.push(in);
        }
        


        int sum=0;

        for(int i:stack){
            sum+=i;
        }
        
        System.out.println(sum);
    }
}