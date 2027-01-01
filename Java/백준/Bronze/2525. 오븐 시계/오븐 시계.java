import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        int hour=scan.nextInt();
        int min=scan.nextInt();
        int spend=scan.nextInt();

        int sHour=spend/60;
        int sMin=spend%60;

        hour+=sHour;
        min+=sMin;

        while(min>=60){
            hour++;
            min-=60;
        }

        while(hour>=24){
            hour-=24;
        }

        System.out.printf("%d %d",hour,min);
    }
}