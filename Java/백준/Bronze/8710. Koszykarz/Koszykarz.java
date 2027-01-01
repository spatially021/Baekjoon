import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int height=scan.nextInt();
        int wish=scan.nextInt();
        int grow=scan.nextInt();

        int diff=wish-height;

        System.out.println(diff%grow==0?diff/grow:diff/grow+1);

    }

}