import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int n=scan.nextInt();
        
        scan.close();
        
        System.out.println((n+1)*2+" "+(n+1)*3);
        
    }
}