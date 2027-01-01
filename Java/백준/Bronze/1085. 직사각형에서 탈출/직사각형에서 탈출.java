import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);
        int x=scan.nextInt();
        int y=scan.nextInt();
        int w=scan.nextInt();
        int h=scan.nextInt();

        int tempX=w-x;
        int tempY=h-y;

        if(x>tempX){
            if(y>tempY) System.out.println(Math.min(tempX, tempY));
            else System.out.println(Math.min(tempX,y));
        }else{
            if(y>tempY) System.out.println(Math.min(x, tempY));
            else System.out.println(Math.min(x,y));
        }

    }
}