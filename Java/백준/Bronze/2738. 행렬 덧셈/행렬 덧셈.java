import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int m=scan.nextInt();
        int n=scan.nextInt();
        int[][] a=new int[m][n];
        int[][] b=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                a[i][j]=scan.nextInt();
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                b[i][j]=scan.nextInt();
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print((a[i][j]+b[i][j])+" ");
            }
            System.out.println("");
        }


    }
}