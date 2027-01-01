import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int cnt=scan.nextInt();
        int a,b,result;
        for(int i=1;i<=cnt;i++){
            a=scan.nextInt();
            b=scan.nextInt();
            result=a+b;
            System.out.println("Case #"+i+": "+result);
        }
    }
}