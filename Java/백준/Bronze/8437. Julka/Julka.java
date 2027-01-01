import java.math.BigDecimal;
import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();


        BigDecimal total=scan.nextBigDecimal();
        BigDecimal sub=scan.nextBigDecimal();
        
        BigDecimal x=(total.add(sub)).divide(new BigDecimal(2));
        BigDecimal y=x.subtract(sub);

        sb.append(x).append("\n").append(y);
        
        System.out.println(sb);

        scan.close();

    }
}