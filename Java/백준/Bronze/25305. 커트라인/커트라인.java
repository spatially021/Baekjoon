import java.util.Scanner;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int pNum=scan.nextInt();
        int cutline=scan.nextInt();
        int[] scores=new int[pNum];
        for(int i=0;i<pNum;i++){
            scores[i]=scan.nextInt();
        }
        Arrays.sort(scores);
        int[] temp=new int[pNum];
        int num=pNum-1;
        for(int i=0;i<pNum;i++){
            temp[i]=scores[num];
            num--;
        }
        System.out.println(temp[cutline-1]);
    }
}