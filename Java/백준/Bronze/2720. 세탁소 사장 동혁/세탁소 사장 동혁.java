import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        int[] rest=new int[]{25,10,5,1};

        int cnt=scan.nextInt();
        int[] money=new int[cnt];

        for(int i=0;i<cnt;i++){
            money[i]=scan.nextInt();
        }

        for(int i=0;i<cnt;i++){
            int mon=money[i];
            int[] out=new int[4];
            for(int j=0;j<4;j++){
                while(mon>=rest[j]){
                    out[j]=mon/rest[j];
                    mon%=rest[j];
                }
            }

            for(int j=0;j<4;j++){
                System.out.print(out[j]+" ");
            }

            System.out.println();
        }

    }
}