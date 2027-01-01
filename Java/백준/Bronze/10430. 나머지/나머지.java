import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        int c=scan.nextInt();
        int i,j,k;
        i=a+b;
        int result1=i%c;
        i=a+c;
        j=b+c;
        k=i+j;
        int result2=k%c;
        i=a*b;
        int result3=i%c;
        i=a%c;
        j=b%c;
        k=i*j;
        int result4=k%c;
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
    }
}