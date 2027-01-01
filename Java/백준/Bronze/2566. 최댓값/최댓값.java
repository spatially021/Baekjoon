import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int[][] num=new int[9][9];

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                num[i][j]=scan.nextInt();
            }
        }

        int max=-1;
        int row=-1;
        int line=-1;

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(num[i][j]>max){
                    max=num[i][j];
                    row=i;
                    line=j;
                }
            }
        }

        System.out.println(max+"\n"+(row+1)+" "+(line+1));

    }
}