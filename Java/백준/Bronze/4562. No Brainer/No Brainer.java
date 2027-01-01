import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();

        for(int i=1;i<=cnt;i++)
            System.out.println(scan.nextInt()>=scan.nextInt()?"MMM BRAINS":"NO BRAINS");
        
    }

}
