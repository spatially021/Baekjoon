import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        while (true) {
            int a=scan.nextInt(),b=scan.nextInt();
            if(a==0&&b==0) break;
            sb.append(a>b?"Yes":"No").append("\n");
        }


        System.out.println(sb);

        scan.close();

    }
}