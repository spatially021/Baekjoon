import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int in = scan.nextInt();
        int bin = scan.nextInt();
        StringBuilder sb = new StringBuilder();
        int rest;


        while (in > 0) {

            rest = in % bin;

            char tmp;
            if (rest < 10) {
                tmp = (char) ((rest + '0'));
            } else {
                tmp = (char) ((rest + 'A' - 10));
            }
            sb.append(tmp);

            in /= bin;
        }

        StringBuilder out=new StringBuilder();

        for(int i=sb.length()-1;i>=0;i--){
            out.append(sb.charAt(i));
        }

        System.out.println(out);

    }
}