import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        
        String in=scan.next();
        int num=scan.nextInt();
        String[] t=in.split("");
        System.out.println(t[num-1]);
        
    }
}