import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a,b,result;
        int cnt=scan.nextInt();
        for(int i=0;i<cnt;i++){
            a=scan.nextInt();
            b=scan.nextInt();
            result=a+b;
            System.out.println(result);
        
        }
    }
}