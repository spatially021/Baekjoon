import java.util.Scanner;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int[] input=new int[5];
        int sum=0;
        for(int i=0;i<5;i++){
            input[i]=scan.nextInt();
            sum+=input[i];
        }
        System.out.println(sum/5);
        Arrays.sort(input);
       System.out.println(input[2]);
    }
}