import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int L=scan.nextInt();
        
        int t=L/5;
        t+=L%5>0?1:0;
        
        System.out.println(t);
        
    }
}