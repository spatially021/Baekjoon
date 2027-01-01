import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        sb.append(scan.nextInt()+scan.nextInt());

        System.out.println(sb);

        scan.close();

    }
}