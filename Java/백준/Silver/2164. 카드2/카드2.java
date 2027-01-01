import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        Queue<Integer> queue=new LinkedList<>();
        
        for(int i=1;i<=num;i++){
            queue.add(i);
        }

        int cnt=1;
        
        while(queue.size()>1){
            if(cnt%2==1){
                queue.poll();
            }else{
                queue.add(queue.poll());
            }
            
            cnt++;
        }
        System.out.println(queue.peek());
    }
}