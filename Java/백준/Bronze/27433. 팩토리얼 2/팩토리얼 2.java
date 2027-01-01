import java.util.Scanner;

class Main{
    public static void main(String[] args){
       
        Scanner scan=new Scanner(System.in);
        
        long num=scan.nextInt();
        
        scan.close();
        
        System.out.println(fac(num));
        
    }
    
   static long fac(long num){
        
        return num==0?1:num*fac(num-1);
    }
}