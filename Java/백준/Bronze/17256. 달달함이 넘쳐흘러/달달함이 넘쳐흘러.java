import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Cake A = new Cake(scan.nextInt(), scan.nextInt(), scan.nextInt());
        Cake C = new Cake(scan.nextInt(), scan.nextInt(), scan.nextInt());

        scan.close();

        System.out.println((C.x - A.z) + " " + (C.y / A.y) + " " + (C.z - A.x));

    }
}

class Cake {
    int x, y, z;

    Cake(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
}