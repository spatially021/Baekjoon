import java.util.Scanner;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int array[]=new int[a];
        for(int i=0;i<a;i++){
            array[i]=scan.nextInt();
        }
        scan.close();
        Arrays.sort(array);
        System.out.println(array[0]+" "+array[a-1]);
        
    }
}