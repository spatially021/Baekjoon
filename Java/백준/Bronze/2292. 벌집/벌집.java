import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        int num=scan.nextInt();
        int cnt=1;


        while(num>1){
            num-=6*(cnt);
            cnt++;
        }

        System.out.println(cnt);

    }
}