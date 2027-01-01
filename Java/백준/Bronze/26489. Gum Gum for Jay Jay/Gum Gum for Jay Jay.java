import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int counter=0;
        while (scan.hasNextLine()) {
            scan.nextLine();
            counter++;
        }
        scan.close();

        System.out.println(counter);

    }
}