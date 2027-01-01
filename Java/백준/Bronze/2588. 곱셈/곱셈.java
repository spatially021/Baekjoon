import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int i,j;
        i=scan.nextInt();
        j=scan.nextInt();
        int a,b,c;
        a=j/100;
        b=j%100/10;
        c=j%100%10;
        int result1,result2,result3,result;
        result3=i*a;
        result2=i*b;
        result1=i*c;
        result=i*j;
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result);
    }
}