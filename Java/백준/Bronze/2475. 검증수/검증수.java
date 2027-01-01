import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int sum=0;
        for(int i=0;i<5;i++){
            int num=scan.nextInt();
            sum+=num*num;
        }

        sb.append(sum%10);

        System.out.println(sb);

        scan.close();

    }
}