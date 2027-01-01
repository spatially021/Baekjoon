import java.math.BigInteger;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

        BigInteger a=scan.nextBigInteger(),b=scan.nextBigInteger(),c=scan.nextBigInteger();

        scan.close();

        b=b.subtract(c);
        b=b.divide(a);

        System.out.println(b);
    }
}