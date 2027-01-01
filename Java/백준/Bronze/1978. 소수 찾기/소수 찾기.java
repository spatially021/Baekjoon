import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        int c=scan.nextInt();
        int cnt=0;

        for(int j=0;j<c;j++){
            int num=scan.nextInt();
            int temp=0;
            for(int i=1;i<=num;i++){
                if(num%i==0) temp++;
            }

            if(temp==2) cnt++;
        }

        System.out.println(cnt);
        scan.close();
    }
}