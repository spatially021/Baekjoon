import java.math.BigDecimal;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        BigDecimal a=scan.nextBigDecimal(),b=scan.nextBigDecimal();
        scan.close();

        System.out.println(a.add(b).multiply(a.subtract(b)));
        
    }
}