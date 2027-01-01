import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int[] number = new int[4];

        for (int i = 0; i < 4; i++) {
            number[i] = scan.nextInt();
        }

        if ((number[0] == 8 || number[0] == 9) && (number[3] == 8 || number[3] == 9) && number[1] == number[2])
            System.out.println("ignore");
        else System.out.println("answer");


    }
}