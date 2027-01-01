import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int up = scan.nextInt();
        int down = scan.nextInt();
        int height = scan.nextInt();
        int cnt;

        int able = up - down;

        int real=height-down;

        cnt = real % able == 0 ? real / able : (real / able) + 1;

        System.out.println(cnt);

    }
}