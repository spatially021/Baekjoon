import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int W=scan.nextInt();
        int H=scan.nextInt();
        
        scan.close();
        
        System.out.println(W*H*0.5f);
        
    }
}