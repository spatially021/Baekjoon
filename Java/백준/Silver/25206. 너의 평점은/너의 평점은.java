import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        float sum=0;
        float cnt=0;
        for(int i=0;i<20;i++){
            String s=scan.nextLine();
            String[] arr=s.split(" ");
            cnt+=Float.parseFloat(arr[1]);
            switch(arr[2]){
                case "A+":
                    sum+=(Float.parseFloat(arr[1])*4.5f);
                    break;
                case "A0":
                    sum+=(Float.parseFloat(arr[1])*4.0f);
                    break;
                case "B+":
                    sum+=(Float.parseFloat(arr[1])*3.5f);
                    break;
                case "B0":
                    sum+=(Float.parseFloat(arr[1])*3.0f);
                    break;
                case "C+":
                    sum+=(Float.parseFloat(arr[1])*2.5f);
                    break;
                case "C0":
                    sum+=(Float.parseFloat(arr[1])*2.0f);
                    break;
                case "D+":
                    sum+=(Float.parseFloat(arr[1])*1.5f);
                    break;
                case "D0":
                    sum+= Float.parseFloat(arr[1]);
                    break;
                case "F":
                    sum+=(Float.parseFloat(arr[1])*0f);
                    break;
                case "P":
                    cnt-=Float.parseFloat(arr[1]);
            }
        }
        System.out.println(sum/cnt);
    }
}