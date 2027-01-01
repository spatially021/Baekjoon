import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int limit= scan.nextInt();
        int speed=scan.nextInt();

        int dis=speed-limit;

        if(dis<=0) System.out.println("Congratulations, you are within the speed limit!");
        else if(dis<=20) System.out.println("You are speeding and your fine is $100.");
        else if(dis<=30) System.out.println("You are speeding and your fine is $270.");
        else System.out.println("You are speeding and your fine is $500.");

    }
}