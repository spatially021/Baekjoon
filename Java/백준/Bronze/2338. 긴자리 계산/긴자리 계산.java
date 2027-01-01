import java.math.BigDecimal;
import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);

        BigDecimal a=scan.nextBigDecimal(),b=scan.nextBigDecimal();

        StringBuilder sb=new StringBuilder();
        sb.append(a.add(b)).append("\n").append(a.subtract(b)).append("\n").append(a.multiply(b));

        System.out.println(sb);

        scan.close();

    }
}