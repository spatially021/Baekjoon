import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int hour=scan.nextInt();
        int minute=scan.nextInt();

        scan.close();
        int spend=(hour-9)*60+minute;

        System.out.println(spend);
    }
}