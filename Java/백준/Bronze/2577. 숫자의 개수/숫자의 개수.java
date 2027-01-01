import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int[] num=new int[3];
        int[] x={0,0,0,0,0,0,0,0,0,0};
        int result;
        num[0]=scan.nextInt();
        num[1]=scan.nextInt();
        num[2]=scan.nextInt();
        int out=num[0]*num[1]*num[2];
        for(int i=1;out>0;i++){
            result=out%10;
            if(result==0) x[0]++;
            else if(result==1) x[1]++;
            else if(result==2) x[2]++;
            else if(result==3) x[3]++;
            else if(result==4) x[4]++;
            else if(result==5) x[5]++;
            else if(result==6) x[6]++;
            else if(result==7) x[7]++;
            else if(result==8) x[8]++;
            else x[9]++;
            out=out/10;

        }
        for(int i=0;i<10;i++){
            System.out.println(x[i]);
        }

    }
}