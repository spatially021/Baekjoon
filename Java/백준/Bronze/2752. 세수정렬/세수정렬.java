import java.util.Arrays;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int[] arr=new int[3];
        for(int i=0;i<3;i++){
            arr[i]=scan.nextInt();
        }

        scan.close();

        Arrays.sort(arr);

        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}