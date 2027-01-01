import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int in=scan.nextInt();
        
        HashMap<Integer,Integer> own=new HashMap<>();
        
        for(int i=0;i<in;i++){
            int input=scan.nextInt();
            
            if(own.get(input)==null){
                own.put(input,1);
            }else{
                own.replace(input, own.get(input)+1);
            }
            
        }
        
        int out=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<out;i++){
            int input=scan.nextInt();
            if(own.get(input)==null) sb.append("0 ");
            else             sb.append(own.get(input)+" ");
        }
        
        System.out.println(sb);
        
    }
}