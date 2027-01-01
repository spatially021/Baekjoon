import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<cnt;i++){
            int input=scan.nextInt();
            sb.append(input).append(" ").append(input).append("\n");
        }

        scan.close();

        System.out.println(sb);

    }
}