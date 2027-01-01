import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();
        scan.nextLine();
        for(int i=0;i<cnt;i++){
            System.out.println((i+1)+". "+scan.nextLine());
        }

    }

}
