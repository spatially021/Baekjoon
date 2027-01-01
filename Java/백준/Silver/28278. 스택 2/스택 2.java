import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        Stack<Integer> stack=new Stack<>();
        
        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            int order=scan.nextInt();

            switch(order){
                case 1:
                    int a=scan.nextInt();
                    stack.push(a);
                    
                    break;
                case 2:
                    if(stack.isEmpty()) sb.append("-1\n");
                    else sb.append(stack.pop()).append("\n");
                    break;
                case 3:
                    sb.append(stack.size()).append("\n");
                    break;
                case 4:
                    if(stack.isEmpty()) sb.append("1\n");
                    else sb.append("0\n");
                        
                    break;
                    
                case 5:
                    if(stack.isEmpty()) sb.append("-1\n");
                    else sb.append(stack.peek()).append("\n");
                    break;
            }
        }
        
        System.out.println(sb);
        
    }
}