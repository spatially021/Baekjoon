import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int cnt=scan.nextInt();
        for(int i=1;i<=cnt;i++){
            for(int j=1;j<=cnt-i;j++){
               System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.print('\n');
        }
    }
}