import java.math.BigDecimal;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        scan.nextInt();
        scan.nextInt();
        BigDecimal a=scan.nextBigDecimal(),b=scan.nextBigDecimal();
        scan.close();
        System.out.println(a.multiply(b));
    }
}