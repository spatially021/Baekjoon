import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int T = scan.nextInt();
        StringBuilder sb=new StringBuilder();

        for (int q = 0; q < T; q++) {
            Vector start = new Vector(scan.nextInt(), scan.nextInt());
            Vector end = new Vector(scan.nextInt(), scan.nextInt());

            int cnt = scan.nextInt();

            Planet[] P = new Planet[cnt];
            for (int i = 0; i < cnt; i++) {
                P[i] = new Planet(scan.nextInt(), scan.nextInt(), scan.nextInt());
            }

            int counter = 0;

            for (Planet p : P) {
                if (isIn(p, start) + isIn(p, end) == 1) counter++;
            }
            sb.append(counter).append("\n");
        }
        scan.close();
        System.out.println(sb);

    }

    private static int isIn(Planet p, Vector v) {
        return (p.x - v.x) * (p.x - v.x) + (p.y - v.y) * (p.y - v.y) <= p.r * p.r ? 1 : 0;
    }

}

class Vector {
    int x, y;

    Vector(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Planet {
    int x, y, r;

    Planet(int x, int y, int r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }
}