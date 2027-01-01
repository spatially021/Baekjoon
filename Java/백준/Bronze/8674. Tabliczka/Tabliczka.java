import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        long height=scan.nextLong();
        long width=scan.nextLong();

        if(width%2==0||height%2==0) System.out.println(0);
        else System.out.println(Math.min(height,width));
        

    }

}