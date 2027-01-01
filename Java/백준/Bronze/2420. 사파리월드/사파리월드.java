import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        long a=scan.nextLong(),b=scan.nextLong();

        sb.append(a-b>=0?a-b:b-a);

        System.out.println(sb);

        scan.close();

    }
}