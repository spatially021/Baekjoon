import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            int num=scan.nextInt();
            String input=scan.next();
            String[] t=input.split("");
            for(String s:t){
                for(int n=0;n<num;n++){
                    sb.append(s);
                }
            }
            
            sb.append("\n");
        }
        
        System.out.println(sb);
    }
}