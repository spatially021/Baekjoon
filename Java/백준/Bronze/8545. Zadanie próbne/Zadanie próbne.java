import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        String s=scan.next();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=s.length()-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        
        System.out.println(sb);
        
    }
    
    
}