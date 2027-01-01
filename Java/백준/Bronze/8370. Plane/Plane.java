import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();


        int a=scan.nextInt(),b=scan.nextInt(),c=scan.nextInt(),d=scan.nextInt();

        sb.append(a*b+c*d);

        System.out.println(sb);

        scan.close();

    }
}