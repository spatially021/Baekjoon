import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int year = scan.nextInt();
        scan.close();
        System.out.println(year - 1946);

    }
}