import java.util.*;

class Main{
    public static void main(String[] args){
        

        Scanner scan=new Scanner(System.in);

        int N=scan.nextInt(),M=scan.nextInt();

        int[][] arr =new int[N][M];

        String[] input=new String[N];

        scan.nextLine();

        for(int i=0;i<N;i++){
            input[i]=scan.nextLine();
        }

        int index=0;
        scan.close();
        for(int i=0;i<N;i++){
            String[] temp=input[index].split("");
            for(int j=0;j<M;j++){
                arr[i][j]=Integer.parseInt(temp[j]);
            }
            index++;
        }

        int min=0;
        int m=N>M?M:N;

        for(int n=0;n<m;n++){
            loop1 :
            for(int i=0;i+n<N;i++){
                for(int j=0;j+n<M;j++){
                    if(arr[i][j]==arr[i][j+n]&&arr[i][j]==arr[i+n][j]&&arr[i][j]==arr[i+n][j+n]){
                        min=n+1;
                        break loop1;
                    }
                }

            }
        }

        System.out.println(min*min);

    }

}