import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt()/4;
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<num;i++){
            sb.append("long ");
        }
        
        sb.append("int");
        
        System.out.println(sb);
        
    }
}