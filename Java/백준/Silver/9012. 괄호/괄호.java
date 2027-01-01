import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        

        for(int n=0;n<cnt;n++){
            
            String in=scan.next();

            String[] temp=in.split("");
            
            boolean end=false;
            
            Stack<Integer> stack=new Stack<>();
            
            for(String s:temp){
                if(s.equals(")")){
                    if(stack.size()!=0) stack.pop();
                    else{
                    System.out.println("NO");
                    end=true;
                    break;                        
                    }

                }else{
                    stack.add(1);
                }
            }
            
            if(!end){
            if(stack.size()==0) System.out.println("YES");
            else System.out.println("NO");                
            }

        }
        
    }
}