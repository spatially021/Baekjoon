import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int cnt=scan.nextInt();
        float[] score=new float[cnt];
        for(int i=0;i<cnt;i++){
            score[i]=scan.nextFloat();
        }
        float max=score[0];
        for(int i=1;i<cnt;i++){
            if(max<score[i]) max=score[i];
        }
        float[] score_chan=new float[cnt];

        for(int i=0;i<cnt;i++){
            score_chan[i]=score[i]/max*100;
        }
        float result=0;
        for(int i=0;i<cnt;i++){
            result+=score_chan[i];
        }
        result/=cnt;
        System.out.println(result);
    }
}