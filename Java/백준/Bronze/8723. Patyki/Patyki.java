import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int[] arr=new int[3];

        for(int i=0;i<3;i++){
            arr[i]=scan.nextInt();
        }

        if(arr[0]==arr[1]&&arr[1]==arr[2]) System.out.println(2);
        else{
            Arrays.sort(arr);
            System.out.println(arr[2]*arr[2]==arr[1]*arr[1]+arr[0]*arr[0]?1:0);
        }

    }

}