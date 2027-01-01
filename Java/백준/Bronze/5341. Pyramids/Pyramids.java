import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        while (true) {
            int input=scan.nextInt();

            if(input==0) break;
            int sum=0;
            for(int i=1;i<=input;i++){
                sum+=i;
            }
            sb.append(sum).append("\n");

        }

        System.out.println(sb);

        scan.close();

    }
}