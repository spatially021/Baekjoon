import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        
        System.out.println(num==1?0:num*(num-1));
        
    }
}