import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        long a=scan.nextLong(),b=scan.nextLong();
        scan.close();

        System.out.println(a==b?1:0);
        
    }
}