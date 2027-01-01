import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int a=scan.nextInt();
        int b=scan.nextInt()*3;
        int c=scan.nextInt();

        System.out.println("The 1-3-sum is "+(a+b+c+91));

    }
}