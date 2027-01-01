import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int sum=0;
        for(int i=0;i<5;i++){
            sum+=scan.nextInt();
        }

        sb.append(sum);

        System.out.println(sb);

        scan.close();

    }
}