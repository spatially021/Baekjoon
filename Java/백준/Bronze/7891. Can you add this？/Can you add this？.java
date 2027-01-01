import java.math.BigDecimal;
import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        for(int i=0;i<cnt;i++){
            BigDecimal a=scan.nextBigDecimal(),b=scan.nextBigDecimal();

            sb.append(a.add(b)).append("\n");
        }

        System.out.println(sb);

        scan.close();

    }
}