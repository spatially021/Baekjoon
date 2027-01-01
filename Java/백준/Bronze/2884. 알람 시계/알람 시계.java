import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int hour=scan.nextInt();
        int minute=scan.nextInt();
        int h,m;
        if(minute-45<0){
            hour-=1;
            if(hour<0) hour=23;
            minute=minute-45;
            m=minute+60;
        }else m=minute-45;
        h=hour;
        System.out.println(h+" "+m);
    }
}