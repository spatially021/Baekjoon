import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int A=scan.nextInt(),B=scan.nextInt(),C=scan.nextInt();

        scan.close();
        int per=B/A;
        per*=3;
        
        System.out.println(per*C);

    }
}