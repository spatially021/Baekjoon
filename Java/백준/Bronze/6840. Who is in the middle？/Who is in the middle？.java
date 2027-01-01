import java.util.Arrays;
import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int[] arr=new int[3];

        for(int i=0;i<3;i++){
            arr[i]=scan.nextInt();
        }

        Arrays.sort(arr);
 
        System.out.println(arr[1]);

        scan.close();

    }
}