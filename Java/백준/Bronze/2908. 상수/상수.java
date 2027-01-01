import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String input=scan.next();

        StringBuffer sb=new StringBuffer(input);

        int a=Integer.parseInt(sb.reverse().toString());

        input=scan.next();

        sb=new StringBuffer(input);

        int b=Integer.parseInt(sb.reverse().toString());


        System.out.println(a>b?a:b);

        scan.close();
    }
}