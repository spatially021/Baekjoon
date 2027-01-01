import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();
        int sum=0;
        for(int i=0;i<cnt;i++){
            sum+=scan.nextInt();
        }

        scan.close();

        System.out.println(sum);

    }
}