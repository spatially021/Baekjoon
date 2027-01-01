import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        String say=scan.next();
        String want=scan.next();

        sb.append(say.length()>=want.length()?"go":"no");

        System.out.println(sb);

        scan.close();

    }
}