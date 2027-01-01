import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

        int a=scan.nextInt()*6+scan.nextInt()*3+scan.nextInt()*2+scan.nextInt()+scan.nextInt()*2;
        int b=scan.nextInt()*6+scan.nextInt()*3+scan.nextInt()*2+scan.nextInt()+scan.nextInt()*2;
        scan.close();

        System.out.println(a+" "+b);
    }
}