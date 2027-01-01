import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a,b,result;
        while(true){
            a=scan.nextInt();
            b=scan.nextInt();
            result=a+b;
            if(result==0) break;
            System.out.println(result);
        }
    }
}