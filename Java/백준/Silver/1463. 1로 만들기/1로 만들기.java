import java.io.*;

class Main {
    private static int min = 100000000;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int num = Integer.parseInt(br.readLine());

        make(num, 0);

        System.out.println(min);

    }

    private static void make(int num, int depth) {
        if (depth >= min)
            return;
        else if (num == 1) {
            min = depth;
            return;
        } else {

            if (num % 3 == 0)
                make(num / 3, depth + 1);
            if (num % 2 == 0)
                make(num / 2, depth + 1);
            make(num - 1, depth + 1);

        }
    }
}