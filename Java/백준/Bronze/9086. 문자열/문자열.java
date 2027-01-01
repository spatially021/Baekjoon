import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<cnt;i++){

            String input=scan.next();

            sb.append(input.charAt(0)).append(input.charAt(input.length()-1)).append("\n");

        }

        System.out.println(sb);

        scan.close();
    }
}