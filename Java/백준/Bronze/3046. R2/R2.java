import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int R1=scan.nextInt();
        int S=scan.nextInt();
        
        scan.close();
        
        System.out.println(S*2-R1);
        
    }
}