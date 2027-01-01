import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        int sum=scan.nextInt()+scan.nextInt()+scan.nextInt()+scan.nextInt();

        System.out.println(sum/60);
        System.out.println(sum%60);

    }
}