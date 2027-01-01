import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        
        int input=scan.nextInt();
        scan.close();
        if(input==0) System.out.println("YONSEI");
        else System.out.println("Leading the Way to the Future");

    }
}