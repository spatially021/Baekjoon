import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt()*3+scan.nextInt()*20+scan.nextInt()*120;
        int b=scan.nextInt()*3+scan.nextInt()*20+scan.nextInt()*120;
        
        System.out.println(a>b?"Max":a==b?"Draw":"Mel");
        
    }
}